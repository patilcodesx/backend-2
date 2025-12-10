package com.renttrack.util;

import java.util.List;

public class PaginationUtil {

    public static class Page<T> {
        private List<T> content;
        private int pageNumber;
        private int pageSize;
        private long totalElements;
        private int totalPages;
        private boolean isFirst;
        private boolean isLast;

        public Page(List<T> content, int pageNumber, int pageSize, long totalElements) {
            this.content = content;
            this.pageNumber = pageNumber;
            this.pageSize = pageSize;
            this.totalElements = totalElements;
            this.totalPages = (int) Math.ceil((double) totalElements / pageSize);
            this.isFirst = pageNumber == 0;
            this.isLast = pageNumber == totalPages - 1;
        }

        public List<T> getContent() {
            return content;
        }

        public int getPageNumber() {
            return pageNumber;
        }

        public int getPageSize() {
            return pageSize;
        }

        public long getTotalElements() {
            return totalElements;
        }

        public int getTotalPages() {
            return totalPages;
        }

        public boolean isFirst() {
            return isFirst;
        }

        public boolean isLast() {
            return isLast;
        }
    }

    public static <T> Page<T> paginate(List<T> list, int pageNumber, int pageSize) {
        int fromIndex = pageNumber * pageSize;
        int toIndex = Math.min(fromIndex + pageSize, list.size());

        if (fromIndex >= list.size()) {
            return new Page<>(List.of(), pageNumber, pageSize, list.size());
        }

        return new Page<>(list.subList(fromIndex, toIndex), pageNumber, pageSize, list.size());
    }
}