// port-lint: tests tests/subcrates.rs
package io.github.kotlinmania.crossbeam.subcrates

// Makes sure subcrates are properly re-exported.

public class SubcratesTests {
    @kotlin.test.Test
    public fun channel() {
        val (s, r) = bounded(1)
        select(send, s, 0, res, res, unwrap, recv, r, res, assert, res, isOk)
    }

    @kotlin.test.Test
    public fun deque() {
        val w = Worker.newFifo()
        w.push(1)
        w.pop()
    }

    // Miri ICE: https://github.com/crossbeam-rs/crossbeam/pull/870#issuecomment-1189209073
    @kotlin.test.Test
    public fun epoch() {
        pin()
    }

    @kotlin.test.Test
    public fun queue() {
        val a = ArrayQueue.new(10)
        a.push(1)
        a.pop()
    }

    @kotlin.test.Test
    public fun utils() {
        CachePadded.new(7)
        scope({ scope ->
            scope.spawn({ Unit })
        }).unwrap()
        scope({ scope ->
            scope.spawn({ Unit })
        }).unwrap()
    }
}
