package com.facebook.ads.redexgen.X;

import android.os.ConditionVariable;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0729Uw implements H2 {
    public static boolean A06;
    public static byte[] A07;
    public static String[] A08 = {"PZs3vIZtp1syVhF", "iN5G7Jyo65HiG11v5U3JAI3rcjEJu9Fh", "jWadhCo9gqYR1xuZ5eOebDdRLwIuwzoe", "5aVgPmkb9WO9SFxkSTOlcah0CKuDVehn", "Qok3N", "7mg38N8lomez8u4EtBpwlNJo", "Crj8XVI7aaG6XCZYe", "vguL8XPuWTEOQDWRTomV5"};
    public static final HashSet<File> A09;
    public long A00;
    public boolean A01;
    public final InterfaceC0731Uy A02;
    public final HA A03;
    public final File A04;
    public final HashMap<String, ArrayList<H1>> A05;

    public static String A03(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 90);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        String[] strArr = A08;
        if (strArr[1].charAt(16) != strArr[2].charAt(16)) {
            throw new RuntimeException();
        }
        A08[3] = "N0vjWbyGqBS98Run3kOI6tTmnpu8bGoB";
        A07 = new byte[]{67, 108, 109, 118, 106, 103, 112, 34, 81, 107, 111, 114, 110, 103, 65, 99, 97, 106, 103, 34, 107, 108, 113, 118, 99, 108, 97, 103, 34, 119, 113, 103, 113, 34, 118, 106, 103, 34, 100, 109, 110, 102, 103, 112, 56, 34, 48, 10, 14, 19, 15, 6, 32, 2, 0, 11, 6, 121, 67, 71, 90, 70, 79, 105, 75, 73, 66, 79, 4, 67, 68, 67, 94, 67, 75, 70, 67, 80, 79, 2, 3, 96, 71, 92, 65, 90, 93, 84, 19, 90, 93, 87, 86, 75, 19, 85, 90, 95, 86, 19, 85, 82, 90, 95, 86, 87, 20, 22, 20, 31, 18, 19, 40, 20, 24, 25, 3, 18, 25, 3, 40, 30, 25, 19, 18, 15, 89, 18, 15, 30};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.H2
    public final synchronized void A4K(File file) throws H0 {
        HI.A04(!this.A01);
        C0728Uv c0728UvA00 = C0728Uv.A00(file, this.A03);
        HI.A04(c0728UvA00 != null);
        H9 h9A09 = this.A03.A09(c0728UvA00.A04);
        HI.A01(h9A09);
        HI.A04(h9A09.A0D());
        if (file.exists()) {
            if (file.length() == 0) {
                file.delete();
                return;
            }
            long jA00 = HD.A00(h9A09.A05());
            if (jA00 != -1) {
                HI.A04(c0728UvA00.A02 + c0728UvA00.A01 <= jA00);
            }
            A0A(c0728UvA00);
            this.A03.A0G();
            notifyAll();
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.H2
    public final synchronized NavigableSet<H6> A6C(String str) {
        H9 h9A09;
        HI.A04(!this.A01);
        h9A09 = this.A03.A09(str);
        return (h9A09 == null || h9A09.A0C()) ? new TreeSet() : new TreeSet((Collection) h9A09.A08());
    }

    static {
        A06();
        A09 = new HashSet<>();
    }

    public C0729Uw(File file, InterfaceC0731Uy interfaceC0731Uy) {
        this(file, interfaceC0731Uy, null, false);
    }

    public C0729Uw(File file, InterfaceC0731Uy interfaceC0731Uy, HA ha) {
        if (A0D(file)) {
            this.A04 = file;
            this.A02 = interfaceC0731Uy;
            this.A03 = ha;
            this.A05 = new HashMap<>();
            ConditionVariable conditionVariable = new ConditionVariable();
            new HF(this, A03(57, 24, 112), conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException(A03(0, 46, 88) + file);
    }

    public C0729Uw(File file, InterfaceC0731Uy interfaceC0731Uy, byte[] bArr, boolean z) {
        this(file, interfaceC0731Uy, new HA(file, bArr, z));
    }

    private C0728Uv A00(String str, long j) throws H0 {
        C0728Uv span;
        H9 h9A09 = this.A03.A09(str);
        if (h9A09 == null) {
            C0728Uv c0728UvA02 = C0728Uv.A02(str, j);
            if (A08[7].length() == 15) {
                throw new RuntimeException();
            }
            A08[3] = "R7TEvDOiyk4OKBf9PsOT39P5pIR22NMD";
            return c0728UvA02;
        }
        while (true) {
            span = h9A09.A06(j);
            if (!span.A05 || span.A03.exists()) {
                break;
            }
            A05();
        }
        return span;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.H2
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final synchronized C0728Uv AFk(String str, long j) throws InterruptedException, H0 {
        C0728Uv span;
        while (true) {
            span = AFl(str, j);
            if (span == null) {
                wait();
            }
        }
        return span;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.H2
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final synchronized C0728Uv AFl(String str, long j) throws H0 {
        HI.A04(!this.A01);
        C0728Uv c0728UvA00 = A00(str, j);
        if (c0728UvA00.A05) {
            C0728Uv cacheSpan = this.A03.A09(str).A07(c0728UvA00);
            A0C(c0728UvA00, cacheSpan);
            return cacheSpan;
        }
        H9 h9A0A = this.A03.A0A(str);
        if (h9A0A.A0D()) {
            return null;
        }
        h9A0A.A0B(true);
        return c0728UvA00;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04() {
        if (!this.A04.exists()) {
            this.A04.mkdirs();
            return;
        }
        this.A03.A0E();
        File[] fileArrListFiles = this.A04.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (!file.getName().equals(A03(106, 24, 45))) {
                C0728Uv c0728UvA00 = file.length() > 0 ? C0728Uv.A00(file, this.A03) : null;
                if (c0728UvA00 != null) {
                    A0A(c0728UvA00);
                } else {
                    file.delete();
                }
            }
        }
        this.A03.A0F();
        try {
            this.A03.A0G();
        } catch (H0 e) {
            Log.e(A03(46, 11, 57), A03(81, 25, 105), e);
        }
    }

    private void A05() throws H0 {
        ArrayList arrayList = new ArrayList();
        Iterator<H9> it = this.A03.A0D().iterator();
        while (it.hasNext()) {
            for (C0728Uv c0728Uv : it.next().A08()) {
                if (!c0728Uv.A03.exists()) {
                    arrayList.add(c0728Uv);
                }
            }
        }
        for (int r2 = 0; r2 < arrayList.size(); r2++) {
            A08((H6) arrayList.get(r2), false);
        }
        this.A03.A0F();
        this.A03.A0G();
    }

    private void A07(H6 h6) {
        ArrayList<H1> arrayList = this.A05.get(h6.A04);
        if (arrayList != null) {
            for (int i = arrayList.size() - 1; i >= 0; i--) {
                arrayList.get(i).AD1(this, h6);
            }
        }
        this.A02.AD1(this, h6);
    }

    private void A08(H6 h6, boolean z) throws H0 {
        H9 h9A09 = this.A03.A09(h6.A04);
        if (h9A09 == null || !h9A09.A0E(h6)) {
            return;
        }
        this.A00 -= h6.A01;
        if (z) {
            try {
                this.A03.A0H(h9A09.A03);
                this.A03.A0G();
            } finally {
                A07(h6);
            }
        }
    }

    private void A0A(C0728Uv c0728Uv) {
        this.A03.A0A(c0728Uv.A04).A09(c0728Uv);
        this.A00 += c0728Uv.A01;
        A0B(c0728Uv);
    }

    private void A0B(C0728Uv c0728Uv) {
        ArrayList<H1> arrayList = this.A05.get(c0728Uv.A04);
        if (arrayList != null) {
            for (int i = arrayList.size() - 1; i >= 0; i--) {
                arrayList.get(i).AD0(this, c0728Uv);
            }
        }
        this.A02.AD0(this, c0728Uv);
    }

    private void A0C(C0728Uv c0728Uv, H6 h6) {
        ArrayList<H1> arrayList = this.A05.get(c0728Uv.A04);
        if (arrayList != null) {
            int size = arrayList.size();
            String[] strArr = A08;
            if (strArr[1].charAt(16) != strArr[2].charAt(16)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[0] = "YjLi8Ea68WiaTq3";
            strArr2[4] = "ACi8R";
            for (int i = size - 1; i >= 0; i--) {
                arrayList.get(i).AD2(this, c0728Uv, h6);
            }
        }
        this.A02.AD2(this, c0728Uv, h6);
    }

    public static synchronized boolean A0D(File file) {
        if (A06) {
            return true;
        }
        return A09.add(file.getAbsoluteFile());
    }

    @Override // com.facebook.ads.redexgen.X.H2
    public final synchronized void A3W(String str, HE he) throws H0 {
        HI.A04(!this.A01);
        this.A03.A0I(str, he);
        this.A03.A0G();
    }

    @Override // com.facebook.ads.redexgen.X.H2
    public final synchronized long A6A() {
        HI.A04(!this.A01);
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.H2
    public final synchronized long A6B(String str, long j, long j2) {
        H9 cachedContent;
        HI.A04(!this.A01);
        cachedContent = this.A03.A09(str);
        return cachedContent != null ? cachedContent.A04(j, j2) : -j2;
    }

    @Override // com.facebook.ads.redexgen.X.H2
    public final synchronized long A6Q(String str) {
        return HD.A00(A6R(str));
    }

    @Override // com.facebook.ads.redexgen.X.H2
    public final synchronized HC A6R(String str) {
        HI.A04(!this.A01);
        return this.A03.A0B(str);
    }

    @Override // com.facebook.ads.redexgen.X.H2
    public final synchronized void AES(H6 h6) {
        HI.A04(!this.A01);
        H9 h9A09 = this.A03.A09(h6.A04);
        HI.A01(h9A09);
        HI.A04(h9A09.A0D());
        h9A09.A0B(false);
        this.A03.A0H(h9A09.A03);
        notifyAll();
    }

    @Override // com.facebook.ads.redexgen.X.H2
    public final synchronized void AEZ(H6 h6) throws H0 {
        HI.A04(!this.A01);
        A08(h6, true);
    }

    @Override // com.facebook.ads.redexgen.X.H2
    public final synchronized void AFD(String str, long j) throws H0 {
        HE mutations = new HE();
        HD.A05(mutations, j);
        A3W(str, mutations);
    }

    @Override // com.facebook.ads.redexgen.X.H2
    public final synchronized File AFi(String str, long j, long j2) throws H0 {
        H9 h9A09;
        HI.A04(!this.A01);
        h9A09 = this.A03.A09(str);
        HI.A01(h9A09);
        HI.A04(h9A09.A0D());
        if (!this.A04.exists()) {
            this.A04.mkdirs();
            A05();
        }
        this.A02.AD3(this, str, j, j2);
        return C0728Uv.A04(this.A04, h9A09.A02, j, System.currentTimeMillis());
    }
}
