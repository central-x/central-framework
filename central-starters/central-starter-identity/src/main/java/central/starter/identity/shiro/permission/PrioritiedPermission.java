package central.starter.identity.shiro.permission;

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

import lombok.Getter;
import org.apache.shiro.authz.Permission;
import org.apache.shiro.authz.permission.WildcardPermission;
import org.springframework.core.PriorityOrdered;

import java.io.Serial;

/// Prioritied Permission
///
/// 具有优先级的权限
///
/// 优先级高的去比较优先级低的
///
/// @author Alan Yeh
public class PrioritiedPermission extends WildcardPermission implements PriorityOrdered {
    @Serial
    private static final long serialVersionUID = 1848331217785260644L;

    @Getter
    private final int order;

    public PrioritiedPermission(String permission) {
        this(permission, PriorityOrdered.LOWEST_PRECEDENCE);
    }

    public PrioritiedPermission(String permission, int order) {
        super(permission);
        this.order = order;
    }

    @Override
    public boolean implies(Permission permission) {
        if (permission instanceof PriorityOrdered prioritiedPermission) {
            if (prioritiedPermission.getOrder() < this.getOrder()) {
                return permission.implies(this);
            }
        }
        return super.implies(permission);
    }
}
