package com.facebook.ads.redexgen.X;

import com.facebook.ads.redexgen.X.XD;
import com.facebook.ads.redexgen.X.XE;
import java.lang.Exception;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class XC<I extends XE, O extends XD, E extends Exception> implements InterfaceC0251At<I, O, E> {
    public int A00;
    public int A01;
    public int A02;
    public I A03;
    public E A04;
    public boolean A05;
    public boolean A06;
    public final Thread A08;
    public final I[] A0B;
    public final O[] A0C;
    public final Object A07 = new Object();
    public final ArrayDeque<I> A09 = new ArrayDeque<>();
    public final ArrayDeque<O> A0A = new ArrayDeque<>();

    public abstract I A0T();

    public abstract O A0V();

    public abstract E A0W(I r1, O o, boolean z);

    public abstract E A0X(Throwable th);

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XC != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.XE, O extends com.facebook.ads.redexgen.X.XD, E extends java.lang.Exception> */
    public XC(I[] r4, O[] oArr) {
        this.A0B = r4;
        this.A00 = r4.length;
        for (int r2 = 0; r2 < this.A00; r2++) {
            ((I[]) this.A0B)[r2] = A0T();
        }
        this.A0C = oArr;
        this.A01 = oArr.length;
        for (int r3 = 0; r3 < this.A01; r3++) {
            ((O[]) this.A0C)[r3] = A0V();
        }
        C0254Aw c0254Aw = new C0254Aw(this);
        this.A08 = c0254Aw;
        c0254Aw.start();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XC != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.XE, O extends com.facebook.ads.redexgen.X.XD, E extends java.lang.Exception> */
    private void A0K() {
        if (A0Q()) {
            this.A07.notify();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends java.lang.Exception */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XC != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.XE, O extends com.facebook.ads.redexgen.X.XD, E extends java.lang.Exception> */
    private void A0L() throws Exception {
        E e = this.A04;
        if (e == null) {
        } else {
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XC != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.XE, O extends com.facebook.ads.redexgen.X.XD, E extends java.lang.Exception> */
    public void A0M() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (A0R());
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XC != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.XE, O extends com.facebook.ads.redexgen.X.XD, E extends java.lang.Exception> */
    private void A0N(I inputBuffer) {
        inputBuffer.A07();
        I[] r2 = this.A0B;
        int r1 = this.A00;
        this.A00 = r1 + 1;
        r2[r1] = inputBuffer;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XC != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.XE, O extends com.facebook.ads.redexgen.X.XD, E extends java.lang.Exception> */
    private void A0O(O outputBuffer) {
        outputBuffer.A07();
        O[] oArr = this.A0C;
        int r1 = this.A01;
        this.A01 = r1 + 1;
        oArr[r1] = outputBuffer;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XC != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.XE, O extends com.facebook.ads.redexgen.X.XD, E extends java.lang.Exception> */
    private boolean A0Q() {
        return !this.A09.isEmpty() && this.A01 > 0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XC != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.XE, O extends com.facebook.ads.redexgen.X.XD, E extends java.lang.Exception> */
    private boolean A0R() throws InterruptedException {
        synchronized (this.A07) {
            while (!this.A06 && !A0Q()) {
                this.A07.wait();
            }
            if (this.A06) {
                return false;
            }
            I r2 = this.A09.removeFirst();
            O[] oArr = this.A0C;
            int r0 = this.A01 - 1;
            this.A01 = r0;
            O o = oArr[r0];
            boolean z = this.A05;
            this.A05 = false;
            if (r2.A04()) {
                o.A00(4);
            } else {
                if (r2.A03()) {
                    o.A00(Integer.MIN_VALUE);
                }
                try {
                    this.A04 = A0W(r2, o, z);
                } catch (OutOfMemoryError e) {
                    this.A04 = (E) A0X(e);
                } catch (RuntimeException e2) {
                    this.A04 = (E) A0X(e2);
                }
                if (this.A04 != null) {
                    synchronized (this.A07) {
                    }
                    return false;
                }
            }
            synchronized (this.A07) {
                if (this.A05) {
                    A0O(o);
                } else if (o.A03()) {
                    this.A02++;
                    A0O(o);
                } else {
                    o.A00 = this.A02;
                    this.A02 = 0;
                    this.A0A.addLast(o);
                }
                A0N(r2);
            }
            return true;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XC != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.XE, O extends com.facebook.ads.redexgen.X.XD, E extends java.lang.Exception> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0251At
    /* JADX INFO: renamed from: A0S, reason: merged with bridge method [inline-methods] */
    public final I A50() throws Exception {
        I r0;
        synchronized (this.A07) {
            A0L();
            HI.A04(this.A03 == null);
            int r1 = this.A00;
            if (r1 == 0) {
                r0 = null;
            } else {
                I[] r2 = this.A0B;
                int r3 = r1 - 1;
                this.A00 = r3;
                r0 = r2[r3];
            }
            this.A03 = r0;
        }
        return r0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XC != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.XE, O extends com.facebook.ads.redexgen.X.XD, E extends java.lang.Exception> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0251At
    /* JADX INFO: renamed from: A0U, reason: merged with bridge method [inline-methods] */
    public final O A51() throws Exception {
        synchronized (this.A07) {
            A0L();
            if (this.A0A.isEmpty()) {
                return null;
            }
            return this.A0A.removeFirst();
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XC != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.XE, O extends com.facebook.ads.redexgen.X.XD, E extends java.lang.Exception> */
    public final void A0Y(int r5) {
        HI.A04(this.A00 == this.A0B.length);
        for (I r0 : this.A0B) {
            r0.A09(r5);
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XC != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.XE, O extends com.facebook.ads.redexgen.X.XD, E extends java.lang.Exception> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0251At
    /* JADX INFO: renamed from: A0Z, reason: merged with bridge method [inline-methods] */
    public final void AE8(I inputBuffer) throws Exception {
        synchronized (this.A07) {
            A0L();
            HI.A03(inputBuffer == this.A03);
            this.A09.addLast(inputBuffer);
            A0K();
            this.A03 = null;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XC != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.XE, O extends com.facebook.ads.redexgen.X.XD, E extends java.lang.Exception> */
    public void A0a(O outputBuffer) {
        synchronized (this.A07) {
            A0O(outputBuffer);
            A0K();
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XC != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.XE, O extends com.facebook.ads.redexgen.X.XD, E extends java.lang.Exception> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0251At
    public final void AEO() {
        synchronized (this.A07) {
            this.A06 = true;
            this.A07.notify();
        }
        try {
            this.A08.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.XC != com.facebook.ads.internal.exoplayer2.thirdparty.decoder.SimpleDecoder<I extends com.facebook.ads.redexgen.X.XE, O extends com.facebook.ads.redexgen.X.XD, E extends java.lang.Exception> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0251At
    public final void flush() {
        synchronized (this.A07) {
            this.A05 = true;
            this.A02 = 0;
            I r0 = this.A03;
            if (r0 != null) {
                A0N(r0);
                this.A03 = null;
            }
            while (!this.A09.isEmpty()) {
                A0N(this.A09.removeFirst());
            }
            while (!this.A0A.isEmpty()) {
                A0O(this.A0A.removeFirst());
            }
        }
    }
}
