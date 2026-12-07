package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.PriorityQueue;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0397Hl {
    public final Object A01 = new Object();
    public final PriorityQueue<Integer> A02 = new PriorityQueue<>(10, Collections.reverseOrder());
    public int A00 = Integer.MIN_VALUE;

    public final void A00(int r4) {
        synchronized (this.A01) {
            this.A02.add(Integer.valueOf(r4));
            this.A00 = Math.max(this.A00, r4);
        }
    }

    public final void A01(int r3) throws InterruptedException {
        synchronized (this.A01) {
            while (this.A00 != r3) {
                this.A01.wait();
            }
        }
    }

    public final void A02(int r4) throws C0396Hk {
        synchronized (this.A01) {
            if (this.A00 != r4) {
                throw new C0396Hk(r4, this.A00);
            }
        }
    }

    public final void A03(int r4) {
        synchronized (this.A01) {
            this.A02.remove(Integer.valueOf(r4));
            this.A00 = this.A02.isEmpty() ? Integer.MIN_VALUE : this.A02.peek().intValue();
            this.A01.notifyAll();
        }
    }
}
