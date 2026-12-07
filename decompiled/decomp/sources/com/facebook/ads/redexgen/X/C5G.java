package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5G, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C5G {
    public static byte[] A04;
    public final Intent A00;
    public final C5J A01;
    public final YA A02;
    public final InterfaceC0417If A03;

    static {
        A0T();
    }

    public static String A0S(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0T() {
        A04 = new byte[]{51, 54, 13, 54, 51, 38, 51, 13, 48, 39, 60, 54, 62, 55, 31, 20, 29, 21, 18, 25, 24, 61, 24, 56, 29, 8, 29, 62, 9, 18, 24, 16, 25, 85, 90, 79, 82, 77, 94, 122, 95, 127, 90, 79, 90, 121, 78, 85, 95, 87, 94, 65, 86, 68, 82, 65, 87, 86, 87, 101, 90, 87, 86, 92, 114, 87, 119, 82, 71, 82, 113, 70, 93, 87, 95, 86, 16, 15, 2, 3, 9, 57, 18, 15, 11, 3, 57, 22, 9, 10, 10, 15, 8, 1, 57, 15, 8, 18, 3, 20, 16, 7, 10};
    }

    public C5G(C5J c5j, Intent intent, InterfaceC0417If interfaceC0417If, YA ya) {
        this.A01 = c5j;
        this.A00 = intent;
        this.A03 = interfaceC0417If;
        this.A02 = ya;
    }

    public /* synthetic */ C5G(C5J c5j, Intent intent, InterfaceC0417If interfaceC0417If, YA ya, C5F c5f) {
        this(c5j, intent, interfaceC0417If, ya);
    }

    private F0 A00() {
        return (F0) this.A00.getSerializableExtra(A0S(0, 14, 29));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0502Lu A02() {
        C5F c5f = null;
        if (IP.A2H(this.A02)) {
            return new C7I(this.A02, this.A03, new C6Q(this.A02), new C0823Yt(this.A01, c5f), A00());
        }
        return new C7H(this.A02, this.A03, new C6Q(this.A02), new C0823Yt(this.A01, c5f), A00());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C0693Tl A0G() {
        C5J c5j = this.A01;
        return new C0693Tl(c5j, this.A02, this.A03, new C0823Yt(c5j, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TU A0H() {
        return new TU(this.A02, this.A03, new C0823Yt(this.A01, null), A00(), null, new TR());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TU A0I() {
        C0337Ey c0337Ey = (C0337Ey) this.A00.getSerializableExtra(A0S(51, 25, 124));
        return new TU(this.A02, this.A03, new EB(this.A01, null), c0337Ey, c0337Ey.A0S(), new TQ());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TS A0J(RelativeLayout relativeLayout) {
        TS ts = new TS(this.A02, new C0822Ys(this), this.A03, new C0823Yt(this.A01, null));
        ts.A05(relativeLayout);
        ts.A04(this.A00.getIntExtra(A0S(76, 27, 41), 200));
        LV.A0M(relativeLayout, -16777216);
        return ts;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AnonymousClass96 A0K() {
        return new AnonymousClass96(this.A02, this.A03, new C0823Yt(this.A01, null), A00(), new TR(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AnonymousClass96 A0L() {
        return new AnonymousClass96(this.A02, this.A03, new C0823Yt(this.A01, null), (C0337Ey) this.A00.getSerializableExtra(A0S(51, 25, 124)), new TQ(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C0658Sa A0M() {
        C0565Oh c0565OhA02;
        AbstractC0881aS abstractC0881aS = (AbstractC0881aS) this.A00.getSerializableExtra(A0S(33, 18, 116));
        C5F c5f = null;
        if (abstractC0881aS == null || (c0565OhA02 = Oi.A02(abstractC0881aS.A0R())) == null) {
            return null;
        }
        return new C0658Sa(this.A02, new C0823Yt(this.A01, c5f), c0565OhA02, abstractC0881aS.A11());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SD A0N(EnumC0451Jq enumC0451Jq) {
        MM tq;
        InterfaceC0501Lt eb;
        C0879aQ c0879aQ = (C0879aQ) this.A00.getSerializableExtra(A0S(14, 19, 51));
        C5F c5f = null;
        if (enumC0451Jq == EnumC0451Jq.A03) {
            tq = new TR();
            eb = new C0823Yt(this.A01, c5f);
        } else {
            tq = new TQ();
            eb = new EB(this.A01, c5f);
        }
        return new SD(this.A02, tq, this.A03, c0879aQ, new C6Q(this.A02), eb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C8B A0O() {
        return new C8B(this.A02, new TR(), this.A03, A00(), new C6Q(this.A02), new C0823Yt(this.A01, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C7K A0P() {
        return new C7K(this.A02, new TR(), this.A03, A00(), new C6Q(this.A02), new C0823Yt(this.A01, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C7K A0Q() {
        return new C7K(this.A02, new TQ(), this.A03, (C0337Ey) this.A00.getSerializableExtra(A0S(51, 25, 124)), new C6Q(this.A02), new EB(this.A01, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C7H A0R() {
        return new C7H(this.A02, this.A03, new C6Q(this.A02), new C0823Yt(this.A01, null), (C0337Ey) this.A00.getSerializableExtra(A0S(51, 25, 124)));
    }
}
