package br.com.canotdev.carteirab3.marketdata.brapi;

public record BrapiPagination(int page, int limit, int totalItems, int totalPages, boolean hasNextPage) {}