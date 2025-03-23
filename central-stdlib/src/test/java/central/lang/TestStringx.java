package central.lang;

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

import central.util.Mapx;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/// Stringx Test Cases
///
/// @author Alan Yeh
/// @see Stringx
public class TestStringx {

    @Test
    void testEncodeHex() {
        assertEquals("48656c6c6f", Stringx.encodeHex("Hello".getBytes(StandardCharsets.UTF_8)));
        assertEquals("0123456789abcdef", Stringx.encodeHex(new byte[]{0x01, 0x23, 0x45, 0x67, (byte) 0x89, (byte) 0xab, (byte) 0xcd, (byte) 0xef}));
    }

    @Test
    void testDecodeHex() throws ParseException {
        assertArrayEquals("Hello".getBytes(StandardCharsets.UTF_8), Stringx.decodeHex("48656c6c6f"));
        assertArrayEquals(new byte[]{0x01, 0x23, 0x45, 0x67, (byte) 0x89, (byte) 0xab, (byte) 0xcd, (byte) 0xef}, Stringx.decodeHex("0123456789abcdef"));
    }

    @Test
    void testDecodeHexOddLength() {
        assertThrows(ParseException.class, () -> Stringx.decodeHex("123"));
    }

    @Test
    void testEncodeUrl() {
        assertEquals("Hello+World", Stringx.encodeUrl("Hello World"));
        assertEquals("%E4%B8%AD%E6%96%87", Stringx.encodeUrl("中文"));
    }

    @Test
    void testDecodeUrl() {
        assertEquals("Hello World", Stringx.decodeUrl("Hello+World"));
        assertEquals("中文", Stringx.decodeUrl("%E4%B8%AD%E6%96%87"));
    }

    @Test
    void testPaddingRight() {
        assertEquals("hello  ", Stringx.paddingRight("hello", 7, ' '));
        assertEquals("hel", Stringx.paddingRight("hello", 3, ' '));
        assertEquals("hello", Stringx.paddingRight("hello", 5, ' '));
    }

    @Test
    void testPaddingLeft() {
        assertEquals("  hello", Stringx.paddingLeft("hello", 7, ' '));
        assertEquals("hel", Stringx.paddingLeft("hello", 3, ' '));
        assertEquals("hello", Stringx.paddingLeft("hello", 5, ' '));
    }

    @Test
    void testPaddingBoth() {
        assertEquals(" hello ", Stringx.paddingBoth("hello", 7, ' '));
        assertEquals("hel", Stringx.paddingBoth("hello", 3, ' '));
        assertEquals("hello", Stringx.paddingBoth("hello", 5, ' '));
    }

    @Test
    void testIsNullOrEmpty() {
        assertTrue(Stringx.isNullOrEmpty(null));
        assertTrue(Stringx.isNullOrEmpty(""));
        assertFalse(Stringx.isNullOrEmpty(" "));
        assertFalse(Stringx.isNullOrEmpty("hello"));
    }

    @Test
    void testIsAllNullOrEmpty() {
        assertTrue(Stringx.isAllNullOrEmpty(null));
        assertTrue(Stringx.isAllNullOrEmpty("", null, ""));
        assertTrue(Stringx.isAllNullOrEmpty(""));
        assertFalse(Stringx.isAllNullOrEmpty("", "hello"));
    }

    @Test
    void testIsNotEmpty() {
        assertFalse(Stringx.isNotEmpty(null));
        assertFalse(Stringx.isNotEmpty(""));
        assertTrue(Stringx.isNotEmpty(" "));
        assertTrue(Stringx.isNotEmpty("hello"));
    }

    @Test
    void testIsNullOrBlank() {
        assertTrue(Stringx.isNullOrBlank(null));
        assertTrue(Stringx.isNullOrBlank(""));
        assertTrue(Stringx.isNullOrBlank("   "));
        assertFalse(Stringx.isNullOrBlank(" hello "));
    }

    @Test
    void testIsNotBlank() {
        assertFalse(Stringx.isNotBlank(null));
        assertFalse(Stringx.isNotBlank(""));
        assertFalse(Stringx.isNotBlank("   "));
        assertTrue(Stringx.isNotBlank(" hello "));
    }

    @Test
    void testRemovePrefix() {
        assertEquals("world", Stringx.removePrefix("helloworld", "hello"));
        assertEquals("helloworld", Stringx.removePrefix("helloworld", "world"));
        assertNull(Stringx.removePrefix(null, "hello"));
        assertEquals("helloworld", Stringx.removePrefix("helloworld", ""));
    }

    @Test
    void testAddPrefix() {
        assertEquals("helloworld", Stringx.addPrefix("world", "hello"));
        assertEquals("helloworld", Stringx.addPrefix("helloworld", "hello"));
        assertNull(Stringx.addPrefix(null, "hello"));
        assertEquals("world", Stringx.addPrefix("world", ""));
    }

    @Test
    void testAddSuffix() {
        assertEquals("helloworld", Stringx.addSuffix("hello", "world"));
        assertEquals("helloworld", Stringx.addSuffix("helloworld", "world"));
        assertNull(Stringx.addSuffix(null, "world"));
        assertEquals("hello", Stringx.addSuffix("hello", ""));
    }

    @Test
    void testRemoveSuffix() {
        assertEquals("hello", Stringx.removeSuffix("helloworld", "world"));
        assertEquals("helloworld", Stringx.removeSuffix("helloworld", "hello"));
        assertNull(Stringx.removeSuffix(null, "world"));
        assertEquals("helloworld", Stringx.removeSuffix("helloworld", ""));
    }

    @Test
    void testSubstringBefore() {
        assertEquals("hello", Stringx.substringBefore("hello.world", "."));
        assertEquals("hello", Stringx.substringBefore("hello", "."));
    }

    @Test
    void testSubstringAfter() {
        assertEquals(".world", Stringx.substringAfter("hello.world", "."));
        assertEquals("hello", Stringx.substringAfter("hello", "."));
    }

    @Test
    void testEmptyToNull() {
        assertNull(Stringx.emptyToNull(null));
        assertNull(Stringx.emptyToNull(""));
        assertEquals(" ", Stringx.emptyToNull(" "));
        assertEquals("hello", Stringx.emptyToNull("hello"));
    }

    @Test
    void testFormatWithMap() {
        // 基本替换
        assertEquals("Hello Alan", Stringx.format("Hello {name}", Map.of("name", "Alan", "user", "alan")));

        // 重复占位符
        assertEquals("Hello Alan, welcome Alan", Stringx.format("Hello {name}, welcome {name}", Map.of("name", "Alan")));

        // 找不到 key 时保留原占位符
        assertEquals("Hello {name}", Stringx.format("Hello {name}", Map.of("user", "Alan")));

        // 空 Map
        assertEquals("Hello {name}", Stringx.format("Hello {name}", Map.of()));

        // null Map
        assertEquals("Hello {name}", Stringx.format("Hello {name}", (Map<String, Object>) null));

        // value 为 null
        assertEquals("Hello null", Stringx.format("Hello {name}", Mapx.of(Mapx.entry("name", null))));

        // 多个占位符
        assertEquals("Hello Alan, you are 18", Stringx.format("Hello {name}, you are {age}", Map.of("name", "Alan", "age", 18)));
    }

    @Test
    void testFormatWithList() {
        // 基本替换
        assertEquals("Hello Alan, how are you", Stringx.format("Hello {0}, how are {1}", List.of("Alan", "you")));

        // 重复占位符
        assertEquals("Hello Alan, welcome Alan", Stringx.format("Hello {0}, welcome {0}", List.of("Alan")));

        // 索引超出范围时保留原占位符
        assertEquals("Hello {3}, how are you", Stringx.format("Hello {3}, how are {1}", List.of("Alan", "you")));

        // 空 List
        assertEquals("Hello {0}", Stringx.format("Hello {0}", List.of()));

        // null List
        assertEquals("Hello {0}", Stringx.format("Hello {0}", (List<Object>) null));

        // 负数索引
        assertEquals("Hello {-1}", Stringx.format("Hello {-1}", List.of("Alan")));

        // 非数字占位符（如 {name}）应保留原样
        assertEquals("Hello {name}", Stringx.format("Hello {name}", List.of("Alan")));
    }

    @Test
    void testFormatWithVarargs() {
        // 基本替换
        assertEquals("hello world", Stringx.format("{} {}", "hello", "world"));

        // 连续占位符
        assertEquals("hello", Stringx.format("{}", "hello"));

        // 替换值可以为 null
        assertEquals("hello null", Stringx.format("{} {}", "hello", null));
    }

    @Test
    void testJoin() {
        assertEquals("a,b,c", Stringx.join(new String[]{"a", "b", "c"}, ","));
        assertEquals("a", Stringx.join(new String[]{"a"}, ","));
        assertEquals("", Stringx.join(new String[]{}, ","));
        assertEquals("", Stringx.join(null, ","));
    }

    @Test
    void testLowerCaseFirstLetter() {
        assertEquals("hello", Stringx.lowerCaseFirstLetter("Hello"));
        assertEquals("hELLO", Stringx.lowerCaseFirstLetter("HELLO"));
        assertNull(Stringx.lowerCaseFirstLetter(null));
        assertEquals("", Stringx.lowerCaseFirstLetter(""));
    }

    @Test
    void testUpperCaseFirstLetter() {
        assertEquals("Hello", Stringx.upperCaseFirstLetter("hello"));
        assertEquals("HELLO", Stringx.upperCaseFirstLetter("HELLO"));
        assertNull(Stringx.upperCaseFirstLetter(null));
        assertEquals("", Stringx.upperCaseFirstLetter(""));
    }
}