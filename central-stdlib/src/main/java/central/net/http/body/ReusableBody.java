/*
 * MIT License
 *
 * Copyright (c) 2022-present Alan Yeh <alan@yeh.cn>
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package central.net.http.body;

import central.io.Filex;
import central.io.IOStreamx;
import central.util.Guidx;
import central.util.Objectx;
import lombok.SneakyThrows;
import org.apache.commons.io.output.DeferredFileOutputStream;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

/// 可重复使用的请求体
///
/// @author Alan Yeh
public class ReusableBody implements Body {
    private final DeferredFileOutputStream cache;
    private final Body body;

    @SneakyThrows
    public ReusableBody(Body body) {
        this.body = body;
        // 将 Body 缓存起来
        this.cache = DeferredFileOutputStream.builder()
                .setThreshold(8 * 1024 * 1024)
                .setDirectory(Files.createDirectories(Paths.get("./tmp/http")))
                .setPrefix(Guidx.nextID())
//                .setOutputFile(Paths.get("./tmp/http/" + Guidx.nextID() + ".tmp"))
                .setSuffix(".tmp")
                .get();
        IOStreamx.transfer(body.getInputStream(), this.cache);
        this.body.close();
    }

    @Override
    public MediaType getContentType() {
        return this.body.getContentType();
    }

    @Override
    public Long getContentLength() {
        return this.body.getContentLength();
    }

    @Override
    public HttpHeaders getHeaders() {
        return this.body.getHeaders();
    }

    @Override
    public boolean isReusable() {
        return true;
    }

    @Override
    public InputStream getInputStream() throws IOException {
        if (this.cache.isInMemory()) {
            return new ByteArrayInputStream(this.cache.getData());
        } else {
            return new FileInputStream(this.cache.getFile());
        }
    }

    @Override
    @SneakyThrows(IOException.class)
    public String description() {
        if (MediaType.APPLICATION_JSON.isCompatibleWith(this.getContentType()) || MediaType.APPLICATION_XML.isCompatibleWith(this.getContentType())) {
            return IOStreamx.readText(this.getInputStream(), Objectx.getOrDefault(this.getContentType().getCharset(), StandardCharsets.UTF_8));
        } else {
            return this.body.description();
        }
    }

    @Override
    public void close() throws Exception {
        // 释放
        File tmp = this.cache.getFile();
        if (tmp != null) {
            Filex.delete(this.cache.getFile());
        }
    }

    public ReusableBody clone() {
        return new ReusableBody(this);
    }
}
