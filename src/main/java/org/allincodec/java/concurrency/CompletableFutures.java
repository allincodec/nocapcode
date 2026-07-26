package org.allincodec.java.concurrency;

import java.util.concurrent.CompletableFuture;

public class CompletableFutures {


    CompletableFuture<String> userFuture = CompletableFuture.supplyAsync(() -> "Ankit")
            .thenApply(String::toUpperCase);

    CompletableFuture<Integer> calc = CompletableFuture.supplyAsync(() -> 30);


    public void combine() {
        userFuture.thenCombine(calc, (name, num) -> name + " " + num)
                .thenAccept(System.out::println);
    }

    public static void main(String[] args) {
        CompletableFutures c = new CompletableFutures();
        c.combine();
    }

}
