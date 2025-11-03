package caso3;

import java.util.concurrent.atomic.AtomicInteger;

public class Counter {
    private final AtomicInteger value = new AtomicInteger(0);

    public void inc() { value.incrementAndGet(); }
    public int get() { return value.get(); }
}


