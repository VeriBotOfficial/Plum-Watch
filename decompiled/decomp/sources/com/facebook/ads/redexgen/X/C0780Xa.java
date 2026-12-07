package com.facebook.ads.redexgen.X;

import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.ads.internal.util.common.Preconditions;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0780Xa implements InterfaceC01898e {
    public static byte[] A03;
    public static final String A04;
    public final Y9 A00;
    public final InterfaceC01988p<C0414Ic> A01;
    public final InterfaceC01988p<C0414Ic> A02;

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 70);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{102, 100, 43, 34, 100, 48, 61, 52, 33, 126, 100, 24, 61, 28, 47, 60, 55, 45, 10, 45, 54, 43, 56, 62, 60, 11, 60, 58, 54, 43, 61, 29, 56, 45, 56, 59, 56, 42, 60, 105, 72, 65, 72, 89, 72, 73, 13, 72, 91, 72, 67, 89, 23, 13, 15, 66, 101, 109, 104, 97, 96, 36, 112, 107, 36, 103, 104, 97, 101, 118, 36, 97, 114, 97, 106, 112, 119, 36, 119, 112, 107, 118, 101, 99, 97, 97, 70, 78, 75, 66, 67, 7, 83, 72, 7, 67, 66, 84, 66, 85, 78, 70, 75, 78, 93, 66, 7, 70, 73, 7, 66, 81, 66, 73, 83, 7, 65, 85, 72, 74, 7, 67, 70, 83, 70, 69, 70, 84, 66, 7, 107, 76, 68, 65, 72, 73, 13, 89, 66, 13, 64, 66, 91, 72, 13, 72, 91, 72, 67, 89, 94, 13, 75, 95, 66, 64, 13, 68, 67, 0, 75, 65, 68, 74, 69, 89, 13, 94, 89, 66, 95, 76, 74, 72, 13, 79, 76, 78, 70, 13, 89, 66, 13, 72, 91, 72, 67, 89, 94, 13, 73, 76, 89, 76, 79, 76, 94, 72, 118, 81, 89, 92, 85, 84, 16, 68, 95, 16, 64, 81, 66, 67, 85, 16, 81, 94, 16, 85, 70, 85, 94, 68, 16, 86, 66, 95, 93, 16, 89, 94, 29, 86, 92, 89, 87, 88, 68, 16, 67, 68, 95, 66, 81, 87, 85, 123, 92, 84, 81, 88, 89, 29, 73, 82, 29, 79, 88, 92, 89, 29, 73, 85, 88, 29, 83, 72, 80, 95, 88, 79, 29, 82, 91, 29, 88, 75, 88, 83, 73, 78, 29, 91, 79, 82, 80, 29, 89, 92, 73, 92, 95, 92, 78, 88, 12, 43, 35, 38, 47, 46, 106, 62, 37, 106, 57, 47, 56, 35, 43, 38, 35, 48, 47, 106, 43, 46, 106, 47, 60, 47, 36, 62, 105, 78, 70, 76, 73, 71, 72, 84, 13, 97, 68, 101, 86, 69, 78, 84, 115, 84, 79, 82, 65, 71, 69, 114, 69, 67, 79, 82, 68, 100, 65, 84, 65, 66, 65, 83, 69, 56, 15, 9, 5, 24, 14, 74, 14, 11, 30, 11, 8, 11, 25, 15, 74, 12, 11, 3, 6, 31, 24, 15, 74, 5, 9, 9, 31, 24, 24, 15, 14, 74, 29, 2, 15, 4, 74, 24, 15, 11, 14, 3, 4, 13, 74, 15, 28, 15, 4, 30, 25, 68, 61, 40, 40, 57, 49, 44, 40, 28, 25, 12, 25, 47, 34, 95, 72, 78, 66, 95, 73, 114, 73, 76, 89, 76, 79, 76, 94, 72, 65, 87, 65, 65, 91, 93, 92, 109, 91, 86, 46, 56, 46, 46, 52, 50, 51, 2, 41, 52, 48, 56, 100, 121, 125, 117, 49, 42, 46, 32, 43, 88, 85, 92, 73, 12, 23, 18, 23, 22, 14, 23};
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00f0 A[Catch: 8y -> 0x0136, TryCatch #4 {8y -> 0x0136, blocks: (B:33:0x00e4, B:35:0x00f0, B:36:0x00ff, B:22:0x0088, B:24:0x008e, B:26:0x009a, B:27:0x00da, B:39:0x0108, B:40:0x010c, B:42:0x0112, B:43:0x0122, B:44:0x0126, B:46:0x012c), top: B:59:0x00e4 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0147  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final int A0B(int r13, Set<String> set, Set<String> set2) {
        String strA00 = A00(412, 7, 26);
        int r11 = 0;
        int[] r2 = new int[30];
        byte[] bArr = new byte[30000];
        LinkedList linkedList = new LinkedList();
        try {
            linkedList.add(this.A02.A5a(bArr, r2));
            List<JSONObject> listA01 = A01(new LinkedList(), bArr, r2);
            while (((InterfaceC01978o) linkedList.getLast()).AA0()) {
                Arrays.fill(r2, 0);
                linkedList.add(this.A02.A5a(bArr, r2));
                listA01 = A01(listA01, bArr, r2);
            }
            Iterator<JSONObject> it = listA01.iterator();
            while (it.hasNext()) {
                JSONObject next = it.next();
                try {
                    String string = next.getString(A00(423, 2, 0));
                    try {
                        if (set.contains(string)) {
                            int r0 = next.getInt(strA00) + 1;
                            if (r0 < r13) {
                                try {
                                    next.put(strA00, r0);
                                    this.A01.AFq(A09(next));
                                } catch (C02078y e) {
                                    e = e;
                                    if (this.A00.A04().A8o()) {
                                        Log.e(A04, A00(130, 68, 107), e);
                                    }
                                    A05(C01827x.A2K, e);
                                    return r11;
                                } catch (JSONException e2) {
                                    e = e2;
                                    try {
                                        if (this.A00.A04().A8o()) {
                                            Log.e(A04, A00(198, 47, 118), e);
                                        }
                                        A05(C01827x.A2O, e);
                                    } catch (C02078y e3) {
                                        e = e3;
                                        if (this.A00.A04().A8o()) {
                                            Log.e(A04, A00(130, 68, 107), e);
                                        }
                                        A05(C01827x.A2K, e);
                                        return r11;
                                    }
                                }
                            } else {
                                r11++;
                            }
                            it.remove();
                        } else {
                            try {
                                if (set2.contains(string)) {
                                    if (this.A00.A04().A8o()) {
                                        String str = A00(39, 16, 107) + string + A00(0, 11, 2) + next.optString(A00(471, 4, 106), A00(475, 7, 63));
                                    }
                                    it.remove();
                                }
                            } catch (JSONException e4) {
                                e = e4;
                                if (this.A00.A04().A8o()) {
                                    Log.e(A04, A00(198, 47, 118), e);
                                }
                                A05(C01827x.A2O, e);
                            }
                        }
                    } catch (C02078y e5) {
                        e = e5;
                    } catch (JSONException e6) {
                        e = e6;
                    }
                } catch (JSONException e7) {
                    e = e7;
                }
            }
            Iterator<JSONObject> it2 = listA01.iterator();
            while (it2.hasNext()) {
                this.A02.AFq(A09(it2.next()));
            }
            Iterator it3 = linkedList.iterator();
            while (it3.hasNext()) {
                ((InterfaceC01978o) it3.next()).A4y();
            }
        } catch (C02078y e8) {
            e = e8;
        }
        return r11;
    }

    static {
        A03();
        A04 = C0780Xa.class.getSimpleName();
    }

    public C0780Xa(Y9 y9) throws IOException {
        this.A00 = y9;
        this.A01 = new XX(C01958m.A00(A00(11, 28, 31), y9), new C0782Xc(this));
        this.A02 = new XX(C01958m.A00(A00(322, 37, 102), y9), new C0781Xb(this));
    }

    private List<JSONObject> A01(List<JSONObject> list, byte[] bArr, int[] r12) {
        int r8 = 0;
        for (int r5 : r12) {
            if (r5 == 0) {
                break;
            }
            try {
                list.add(A02(bArr, r8, r5));
            } catch (JSONException jsone) {
                if (this.A00.A04().A8o()) {
                    Log.e(A04, A00(85, 45, 97), jsone);
                }
                int start = C01827x.A2O;
                A05(start, jsone);
            }
            r8 += r5;
        }
        return list;
    }

    public static JSONObject A02(byte[] bArr, int r2, int r3) throws JSONException {
        return new JSONObject(new String(Arrays.copyOfRange(bArr, r2, r2 + r3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(int r6, String str) {
        C01837y c01837y = new C01837y(str);
        c01837y.A03(1);
        this.A00.A07().A9N(A00(425, 15, 107), r6, c01837y);
    }

    private void A05(int r6, Throwable th) {
        this.A00.A07().A9M(A00(425, 15, 107), r6, new C01837y(th));
    }

    public static byte[] A07(C7S c7s, String str, C0414Ic c0414Ic) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A00(423, 2, 0), str);
            jSONObject.put(A00(466, 5, 3), c0414Ic.A08());
            jSONObject.put(A00(471, 4, 106), c0414Ic.A06().toString());
            jSONObject.put(A00(462, 4, 86), LM.A02(c0414Ic.A04()));
            jSONObject.put(A00(450, 12, 27), LM.A02(c0414Ic.A03()));
            jSONObject.put(A00(440, 10, 116), c0414Ic.A07());
            String strA00 = A00(419, 4, 62);
            JSONObject eventJson = new JSONObject(c0414Ic.A09());
            jSONObject.put(strA00, eventJson);
            jSONObject.put(A00(412, 7, 26), 0);
        } catch (JSONException e) {
            if (c7s.A04().A8o()) {
                Log.e(A04, A00(294, 28, 12), e);
            }
        }
        return jSONObject.toString().getBytes();
    }

    public static byte[] A09(JSONObject jSONObject) {
        return jSONObject.toString().getBytes();
    }

    public final int A0A() {
        try {
            return this.A01.A7f();
        } catch (C02078y e) {
            if (this.A00.A04().A8o()) {
                Log.e(A04, A00(245, 49, 123), e);
                return 0;
            }
            return 0;
        }
    }

    public final List<JSONObject> A0C(int r8) {
        int totalFetched = 0;
        if (r8 == -1) {
            totalFetched = 1;
            r8 = 30;
        }
        int[] eventSizes = new int[r8];
        byte[] bArr = new byte[r8 * 1000];
        List<JSONObject> linkedList = new LinkedList<>();
        LinkedList linkedList2 = new LinkedList();
        try {
            InterfaceC01978o interfaceC01978oA5a = this.A01.A5a(bArr, eventSizes);
            linkedList2.add(interfaceC01978oA5a);
            int r2 = interfaceC01978oA5a.A5b();
            linkedList = A01(linkedList, bArr, eventSizes);
            while (noLimit && (r2 < r8 || totalFetched != 0)) {
                if (totalFetched == 0) {
                    eventSizes = new int[r8 - r2];
                } else {
                    Arrays.fill(eventSizes, 0);
                }
                interfaceC01978oA5a = this.A01.A5a(bArr, eventSizes);
                linkedList2.add(interfaceC01978oA5a);
                linkedList = A01(linkedList, bArr, eventSizes);
            }
            Iterator<JSONObject> it = linkedList.iterator();
            while (noLimit) {
                this.A02.AFq(A09(it.next()));
            }
            Iterator it2 = linkedList2.iterator();
            while (noLimit) {
                ((InterfaceC01978o) it2.next()).A4y();
            }
        } catch (C02078y e) {
            boolean noLimit = this.A00.A04().A8o();
            if (noLimit) {
                Log.e(A04, A00(359, 53, 44), e);
            }
            A05(C01827x.A2L, e);
        }
        return linkedList;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01898e
    public final void A4G() {
        try {
            this.A01.clear();
            this.A02.clear();
        } catch (C02078y e) {
            if (this.A00.A04().A8o()) {
                Log.e(A04, A00(55, 30, 66), e);
            }
            A05(C01827x.A2I, e);
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8b != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC01898e
    public final void AGT(final C0414Ic c0414Ic, final AbstractC01868b<String> abstractC01868b) {
        Executor executor = ExecutorC0483La.A07;
        final InterfaceC01988p<C0414Ic> interfaceC01988p = this.A01;
        final Y9 y9 = this.A00;
        LX.A00(executor, new AsyncTask<Void, Void, String>(c0414Ic, abstractC01868b, interfaceC01988p, y9) { // from class: com.facebook.ads.redexgen.X.8f
            public static byte[] A05;
            public static String[] A06 = {"eZRg0", "9V6E8W", "xj5QhV", "OA95VIvTvwhgOpg1JzD5APn5ld4Fxl09", "KVXKxw3vFVm2nsonOqXLQ2M9", "1wiEXg5TWKy6aTJl", "hr3sX5JQ1zlqribj", "Vt9t5ut5ZgjhHbMTByjzA5y3IT5Rov5"};
            public C02078y A00;
            public final C7S A01;
            public final AbstractC01868b<String> A02;
            public final InterfaceC01988p<C0414Ic> A03;
            public final C0414Ic A04;

            public static String A00(int r2, int r3, int r4) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, r2, r2 + r3);
                for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
                    bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 55);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A02() {
                A05 = new byte[]{26, 40, 31, 31, 2, 31, 77, 0, 8, 30, 30, 12, 10, 8, 77, 14, 12, 3, 3, 2, 25, 77, 15, 8, 77, 3, 24, 1, 1, 13, 46, 38, 38, 40, 47, 38, 97, 36, 55, 36, 47, 53, 123, 97, 9, 30, 24, 20, 9, 31, 36, 31, 26, 15, 26, 25, 26, 8, 30};
            }

            static {
                A02();
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8b != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8p != com.facebook.ads.internal.eventstorage.record.RecordDatabase<com.facebook.ads.internal.logging.AdEvent> */
            {
                this.A04 = c0414Ic;
                this.A03 = interfaceC01988p;
                this.A02 = abstractC01868b;
                this.A01 = y9;
            }

            private final String A01(Void... voidArr) throws Throwable {
                if (K0.A02(this)) {
                    return null;
                }
                String string = null;
                try {
                    try {
                        string = UUID.randomUUID().toString();
                        this.A01.A07().A8b(this.A04.A06().toString());
                        if (TextUtils.isEmpty(this.A04.A08())) {
                            return null;
                        }
                        if (this.A01.A04().A8o()) {
                            String str = A00(29, 15, 118) + this.A04.A06().toString() + A00(0, 1, 13) + this.A04.A09().toString();
                        }
                        this.A03.AFq(C0780Xa.A07(this.A01, string, this.A04));
                        return string;
                    } catch (C02078y e) {
                        this.A00 = e;
                        InterfaceC01817w interfaceC01817wA07 = this.A01.A07();
                        String eventId = A00(44, 15, 76);
                        interfaceC01817wA07.A9M(eventId, C01827x.A2M, new C01837y(e));
                    }
                } catch (Throwable th) {
                    K0.A00(th, this);
                    return null;
                }
            }

            private final void A03(String str) throws Throwable {
                if (K0.A02(this)) {
                    return;
                }
                try {
                    C02078y c02078y = this.A00;
                    if (c02078y == null) {
                        this.A02.A02(str);
                    } else {
                        this.A02.A01(0, (String) Preconditions.checkNotNull(c02078y.getMessage(), A00(1, 28, 90)));
                    }
                } catch (Throwable th) {
                    K0.A00(th, this);
                    String[] strArr = A06;
                    if (strArr[5].length() != strArr[6].length()) {
                        throw new RuntimeException();
                    }
                    A06[1] = "UcJj";
                }
            }

            @Override // android.os.AsyncTask
            public final /* bridge */ /* synthetic */ String doInBackground(Void[] voidArr) throws Throwable {
                if (K0.A02(this)) {
                    return null;
                }
                try {
                    return A01(voidArr);
                } catch (Throwable th) {
                    K0.A00(th, this);
                    if (A06[7].length() != 31) {
                        throw new RuntimeException();
                    }
                    A06[1] = "V";
                    return null;
                }
            }

            @Override // android.os.AsyncTask
            public final /* bridge */ /* synthetic */ void onPostExecute(String str) throws Throwable {
                if (K0.A02(this)) {
                    return;
                }
                try {
                    A03(str);
                } catch (Throwable th) {
                    K0.A00(th, this);
                }
            }
        }, new Void[0]);
    }
}
