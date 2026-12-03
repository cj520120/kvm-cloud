package cn.ruiyun.cloud.common.bean;

import cn.ruiyun.cloud.common.util.BeanConverter;
import cn.hutool.core.util.ObjectUtil;
import lombok.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Page<T> implements Serializable {
    /**
     *
     */
    private static final long serialVersionUID = 1L;
    /**
     * 当前第几页
     */
    private long page;
    /**
     * 一页显示多少条记录
     */
    private long pageSize;
    /**
     * 总记录数
     */
    private long total;
    /**
     * 总页数
     */
    private long pageCount;
    /**
     * 当前页的记录
     */
    private List<T> list;
    /**
     * 起始位置
     */
    private long index;
    /**
     * 长度
     */
    private long length;

    public static <T> Page<T> create(long total, long index, long length) {
        long nPageCount;
        if (total % length == 0) {
            nPageCount = total / length;
        } else {
            nPageCount = total / length + 1;
        }
        long page = Math.max((index / length) + 1, 0);
        return Page.<T>builder().page(page).index(index).length(length).pageCount(nPageCount).pageSize(length).total(total).build();
    }

    public static <T> Page<T> create(Page<?> page) {
        Page<T> paginationClass = new Page<>();
        paginationClass.page = page.page;
        paginationClass.index = page.index;
        paginationClass.length = page.length;
        paginationClass.pageCount = page.pageCount;
        paginationClass.pageSize = page.pageSize;
        paginationClass.total = page.total;
        return paginationClass;
    }

    public static <T> Page<T> create(Page<?> page, List<T> list) {
        Page<T> paginationClass = new Page<>();
        paginationClass.page = page.page;
        paginationClass.index = page.index;
        paginationClass.length = page.length;
        paginationClass.pageCount = page.pageCount;
        paginationClass.pageSize = page.pageSize;
        paginationClass.total = page.total;
        paginationClass.list = list;
        return paginationClass;
    }

    public static <S, T> Page<T> convert(Page<S> page, BeanConverter.Converter<S, T> converter) {
        Page<T> paginationClass = new Page<>();
        paginationClass.page = page.page;
        paginationClass.index = page.index;
        paginationClass.length = page.length;
        paginationClass.pageCount = page.pageCount;
        paginationClass.pageSize = page.pageSize;
        paginationClass.total = page.total;
        List<S> sourceList = page.getList();
        if (!ObjectUtil.isEmpty(sourceList)) {
            paginationClass.list = sourceList.stream().map(converter::convert).collect(Collectors.toList());
        } else {
            paginationClass.list = new ArrayList<>();
        }
        return paginationClass;
    }
}
