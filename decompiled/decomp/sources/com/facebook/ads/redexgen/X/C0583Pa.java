package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0583Pa {
    public static byte[] A09;
    public static String[] A0A = {"gG8B5BBzXX0tXn8mAXm3GrlCsmKREgEL", "fszKDaGs6AGUXXOQg2WnNIBtS95Yz1Wh", "pnaE4meNhzrzHKSDh8PgaIlwU76aGgw8", "2ARCPk0NRRRG", "SMbVAXo8eG5PUWUAvoNRrVLTO99Zprm", "yA01QlsAfT3JJVyfy2ZKp77MLzjsBWHz", "Xgpz8alFBhAPNTQJpcXFzk4NTQQyuYWJ", "Svb9BuXOcdwLltO0M440Yd8RGfHrN1wk"};
    public final YA A00;
    public final InterfaceC0417If A01;
    public final RX A02;
    public final AbstractC0559Ob A03;
    public final AbstractC0544Nm A04;
    public final MU A05;
    public final C0652Ru A06;
    public final String A07;
    public final Map<String, String> A08;

    public static String A05(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 96);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A09 = new byte[]{62, 42, 57, 53, 61, 43};
    }

    static {
        A08();
    }

    public C0583Pa(YA ya, InterfaceC0417If interfaceC0417If, RX rx, String str, Map<String, String> extraParams) {
        AbstractC0544Nm abstractC0544Nm = new AbstractC0544Nm() { // from class: com.facebook.ads.redexgen.X.7F
            public static String[] A01 = {"m3H5fDZT", "tfUidThth72U8se7Apa4PT2ZGwk9ZGOU", "C7sqCneijRx2oiAJ7jgCjnbvSplD6Hvu", "CUEN1UWJGCJ8qOG4MMTMPK9Ub", "uwIe", "I7QxkSDWYBotgEGySbiUy5NvkBUV0QEh", "dizwBFytggLGpocgnk6CXcKxg", "vsUFvcPPfrfWhSaT8AiBmEZ9b5CjjyAT"};

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC01858a
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(AnonymousClass73 anonymousClass73) {
                C0653Rv c0653Rv = new C0653Rv(this.A00.A07, anonymousClass73.A03(), anonymousClass73.A01(), anonymousClass73.A02());
                if (anonymousClass73.A00() >= 0.05d) {
                    c0653Rv.A06(anonymousClass73.A01());
                }
                this.A00.A06.A0C(c0653Rv);
                String[] strArr = A01;
                if (strArr[6].length() == strArr[0].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A01;
                strArr2[2] = "q64iGrGvaw5ijPmr6ZKPys7vT4QnDerr";
                strArr2[5] = "OAtIhinrRl4iSEKbz1e7g3lvuawk4XhB";
            }
        };
        this.A04 = abstractC0544Nm;
        MU mu = new MU() { // from class: com.facebook.ads.redexgen.X.7D
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC01858a
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(AnonymousClass72 anonymousClass72) {
                this.A00.A09();
            }
        };
        this.A05 = mu;
        AbstractC0559Ob abstractC0559Ob = new AbstractC0559Ob() { // from class: com.facebook.ads.redexgen.X.7C
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.AbstractC01858a
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(AnonymousClass75 anonymousClass75) {
                this.A00.A09();
            }
        };
        this.A03 = abstractC0559Ob;
        this.A00 = ya;
        this.A01 = interfaceC0417If;
        this.A07 = str;
        this.A08 = extraParams;
        this.A02 = rx;
        this.A06 = new C0652Ru(str);
        rx.getEventBus().A03(abstractC0544Nm, mu, abstractC0559Ob);
    }

    private Map<String, String> A07(String str) {
        HashMap map = new HashMap();
        Map<String, String> map2 = this.A08;
        if (map2 != null) {
            map.putAll(map2);
        }
        map.put(A05(0, 6, 56), str);
        return map;
    }

    public final void A09() {
        String strA04 = C0652Ru.A04(this.A06.A0B());
        if (strA04 != null) {
            InterfaceC0417If interfaceC0417If = this.A01;
            if (A0A[4].length() == 13) {
                throw new RuntimeException();
            }
            A0A[3] = "qc6G14080U";
            String encodedFrameData = this.A07;
            interfaceC0417If.A9f(encodedFrameData, A07(strA04));
        }
    }

    public final void A0A() {
        C0635Rc c0635Rc = new C0635Rc(this);
        if (this.A02.A0l()) {
            LP.A00(c0635Rc);
        } else {
            this.A02.getStateHandler().post(c0635Rc);
        }
    }
}
