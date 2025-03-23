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

package central.sql.proxy;

import central.bean.Page;
import central.sql.data.Entity;
import central.sql.proxy.mapper.*;
import central.sql.query.Columns;
import central.sql.query.Conditions;
import central.sql.query.Orders;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;

import java.util.List;

/// 通用 Mapper
///
/// @author Alan Yeh
public interface Mapper<E extends Entity> {
    /// 销毁 ORM 实例
    /// 注意，本操作会导致整个 ORM 需要重新初始化
    ///
    /// @see DestroyHandler
    void destroy();

    /// 创建其它 Mapper
    ///
    /// @param mapper Mapper 类型
    /// @return Mapper 实例
    /// @see GetMapperHandler
    <T extends Mapper<?>> T getMapper(Class<T> mapper);

    /// 插入单条数据
    ///
    /// ```sql
    /// INSERT INTO TABLE(COL1, COL2, COL3, ...) VALUES (?, ?, ?, ...)
    /// ```
    ///
    /// @param entity 数据实体
    /// @return 是否插入成功
    /// @see InsertHandler
    boolean insert(@Nonnull E entity);

    /// 批量插入数据
    ///
    /// ```sql
    /// INSERT INTO TABLE(COL1, COL2, COL3, ...) VALUES (?, ?, ?, ...)
    /// ```
    ///
    /// @param entities 数据实体
    /// @return 已插入的数据数量
    /// @see InsertBatchHandler
    long insertBatch(@Nonnull List<? extends E> entities);

    /// 根据主键批量删除数据
    ///
    /// ```sql
    /// DELETE FROM TABLE WHERE ID IN (?, ?, ?, ...)
    /// ```
    ///
    /// @param ids 数据主键
    /// @return 受影响数据量
    /// @see DeleteByIdsHandler
    long deleteByIds(List<String> ids);

    /// 根据主键删除数据
    ///
    /// ```sql
    /// DELETE FROM TABLE WHERE ID = ?
    /// ```
    ///
    /// @param id 数据主键
    /// @return 受影响数据量
    /// @see DeleteByIdHandler
    long deleteById(@Nonnull String id);

    /// 根据条件删除数据
    ///
    /// @param conditions 参数条件，如果条件为空，将清空表
    /// @return 受影响的数据量
    /// @see DeleteByHandler
    long deleteBy(@Nullable Conditions<? extends E> conditions);

    /// 清空表
    ///
    /// @return 受影响的数据量
    /// @see DeleteAllHandler
    long deleteAll();

    /// 更新数据
    ///
    /// @param entity 待更新数据实体(主键不能为空)
    /// @return 是否更新成功
    /// @see UpdateHandler
    long update(@Nonnull E entity);

    /// 仅更新字段不为 null 的信息
    ///
    /// @param entity 待更新数据实体(主键不能为空)
    /// @return 是否更新成功
    /// @see UpdateByHandler
    long updateBy(@Nonnull E entity);

    /// 根据条件更新数据
    ///
    /// @param entity     待更新数据实体（主键为空）
    /// @param conditions 条件
    /// @return 受影响数据量
    /// @see UpdateByHandler
    long updateBy(@Nonnull E entity, @Nullable Conditions<? extends E> conditions);

    /// 根据主键查询
    ///
    /// 如果没有找到，则返回 null
    ///
    /// ```sql
    /// SELECT * FROM TABLE WHERE ID = ?
    /// ```
    ///
    /// @param id 主键
    /// @return 数据实体
    /// @see FindByIdHandler
    @Nullable
    E findById(@Nullable String id);

    /// 根据主键查询，只返回指定字段信息
    ///
    /// 如果没有找到，则返回 null
    ///
    /// ```sql
    /// SELECT column1, column2, ... FROM TABLE WHERE ID = ?
    /// ```
    ///
    /// @param id      主键
    /// @param columns 字段列表
    /// @return 数据实体
    /// @see FindByIdHandler
    @Nullable
    E findById(@Nullable String id, @Nullable Columns<? extends E> columns);

    /// 根据主键查询
    ///
    /// ```sql
    /// SELECT * FROM TABLE WHERE ID IN (?, ?, ?, ...)
    /// ```
    ///
    /// @param ids 主键列表
    /// @return 数据实体列表
    /// @see FindByIdsHandler
    @Nonnull
    List<E> findByIds(@Nullable List<String> ids);

    /// 根据主键查询
    ///
    /// ```sql
    /// SELECT column1, column2, ... FROM TABLE WHERE ID IN (?, ?, ?, ...)
    /// ```
    ///
    /// @param ids     主键列表
    /// @param columns 字段列表
    /// @return 数据实体列表
    /// @see FindByIdsHandler
    @Nonnull
    List<E> findByIds(@Nullable List<String> ids, @Nullable Columns<? extends E> columns);

    /// 根据条件获取第一条数据
    ///
    /// @param conditions 查询条件
    /// @param orders     排序
    /// @return 实体数据
    /// @see FindFirstByHandler
    @Nullable
    E findFirstBy(@Nullable Conditions<? extends E> conditions, @Nullable Orders<? extends E> orders);

    /// 根据条件获取第一条数据
    ///
    /// @param columns    字段列表
    /// @param conditions 查询条件
    /// @param orders     排序
    /// @return 实体数据
    /// @see FindFirstByHandler
    @Nullable
    E findFirstBy(@Nullable Columns<? extends E> columns, @Nullable Conditions<? extends E> conditions, @Nullable Orders<? extends E> orders);

    /// 根据条件获取第一条数据
    ///
    /// @param conditions 查询条件
    /// @return 实体数据
    /// @see FindFirstByHandler
    @Nullable
    E findFirstBy(@Nullable Conditions<? extends E> conditions);

    /// 根据条件获取第一条数据
    ///
    /// @param columns    字段列表
    /// @param conditions 查询条件
    /// @return 实体数据
    /// @see FindFirstByHandler
    @Nullable
    E findFirstBy(@Nullable Columns<? extends E> columns, @Nullable Conditions<? extends E> conditions);

    /// 根据条件获取实体列表
    ///
    /// @param first      取前几条数据，如果为空，则取所有值
    /// @param offset     偏移量。如果为空，则不偏移。此值在 first 不为空时才生效
    /// @param conditions 查询条件
    /// @param orders     排序
    /// @return 实体列表
    /// @see FindByHandler
    @Nonnull
    List<E> findBy(@Nullable Long first, @Nullable Long offset, @Nullable Conditions<? extends E> conditions, @Nullable Orders<? extends E> orders);

    /// 根据条件获取实体列表
    ///
    /// @param first      取前几条数据，如果为空，则取所有值
    /// @param offset     偏移量。如果为空，则不偏移。此值在 first 不为空时才生效
    /// @param columns    字段列表
    /// @param conditions 查询条件
    /// @param orders     排序
    /// @return 实体列表
    /// @see FindByHandler
    @Nonnull
    List<E> findBy(@Nullable Long first, @Nullable Long offset, @Nullable Columns<? extends E> columns, @Nullable Conditions<? extends E> conditions, @Nullable Orders<? extends E> orders);

    /// 根据条件获取实体列表
    ///
    /// @param conditions 过滤条件
    /// @param orders     排序
    /// @return 实体列表
    /// @see FindByHandler
    @Nonnull
    List<E> findBy(@Nullable Conditions<? extends E> conditions, @Nullable Orders<? extends E> orders);

    /// 根据条件获取实体列表
    ///
    /// @param columns    字段列表
    /// @param conditions 查询条件
    /// @param orders     排序
    /// @return 实体列表
    /// @see FindByHandler
    @Nonnull
    List<E> findBy(@Nullable Columns<? extends E> columns, @Nullable Conditions<? extends E> conditions, @Nullable Orders<? extends E> orders);


    /// 根据条件获取实体列表
    ///
    /// @param conditions 过滤条件
    /// @return 实体列表
    /// @see FindByHandler
    @Nonnull
    List<E> findBy(@Nullable Conditions<? extends E> conditions);

    /// 根据条件获取实体列表
    ///
    /// @param columns    字段列表
    /// @param conditions 查询条件
    /// @return 实体列表
    /// @see FindByHandler
    @Nonnull
    List<E> findBy(@Nullable Columns<? extends E> columns, @Nullable Conditions<? extends E> conditions);

    /// 获取所有数据
    ///
    /// @param orders 排序
    /// @return 实体列表
    /// @see FindAllHandler
    @Nonnull
    List<E> findAll(@Nullable Orders<? extends E> orders);

    /// 获取所有数据
    ///
    /// @param columns 字段列表
    /// @param orders  查询条件
    /// @return 实体列表
    /// @see FindAllHandler
    @Nonnull
    List<E> findAll(@Nullable Columns<? extends E> columns, @Nullable Orders<? extends E> orders);

    /// 获取所有数据
    ///
    /// @return 实体列表
    /// @see FindAllHandler
    @Nonnull
    List<E> findAll();

    /// 根据条件分页查询数据
    ///
    /// @param pageIndex  分页起始（从 1 开始）
    /// @param pageSize   分页大小
    /// @param conditions 查询条件
    /// @param orders     排序
    /// @return 分页结果
    /// @see FindPageByHandler
    @Nonnull
    Page<E> findPageBy(@Nonnull Long pageIndex, @Nonnull Long pageSize, @Nullable Conditions<? extends E> conditions, @Nullable Orders<? extends E> orders);

    /// 根据条件分页查询数据
    ///
    /// @param pageIndex  分页起始（从 1 开始）
    /// @param pageSize   分页大小
    /// @param columns    字段列表
    /// @param conditions 查询条件
    /// @param orders     排序
    /// @return 分页结果
    /// @see FindPageByHandler
    @Nonnull
    Page<E> findPageBy(@Nonnull Long pageIndex, @Nonnull Long pageSize, @Nullable Columns<? extends E> columns, @Nullable Conditions<? extends E> conditions, @Nullable Orders<? extends E> orders);

    /// 询查表的数据量
    ///
    /// ```sql
    /// SELECT COUNT(1) FROM TABLE WHERE 1 = 1
    /// ```
    ///
    /// @return 数量
    /// @see CountHandler
    long count();

    /// 根据条件查询数量
    ///
    /// @param conditions 条件参数
    /// @return 数量
    /// @see CountByHandler
    long countBy(@Nullable Conditions<? extends E> conditions);

    /// 根据条件查询数据是否存在
    ///
    /// @param conditions 条件参数
    /// @return 是否存在满足条件的数据
    /// @see ExistsByHandler
    boolean existsBy(@Nullable Conditions<? extends E> conditions);

    /// 打印 Mapper 信息
    ///
    /// @see ToStringHandler
    @Override
    String toString();
}
