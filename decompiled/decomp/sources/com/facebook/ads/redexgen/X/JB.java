package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class JB implements Runnable {
    public static byte[] A03;
    public final /* synthetic */ C7S A00;
    public final /* synthetic */ JE A01;
    public final /* synthetic */ String A02;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] ^ r4) ^ 121);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{3, 27, 5, 60, 61, 39, 32, 59, 38, 45, 89, 78, 91, 68, 89, 95, 66, 69, 76, 54, 33, 53, 49, 33, 55, 48, 27, 45, 32};
    }

    public JB(JE je, String str, C7S c7s) {
        this.A01 = je;
        this.A02 = str;
        this.A00 = c7s;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        ArrayList<JD> arrayList;
        if (K0.A02(this)) {
            return;
        }
        try {
            C01837y c01837y = new C01837y(A00(0, 3, 52));
            JSONObject jSONObject = new JSONObject();
            JSONArray logArray = new JSONArray();
            jSONObject.put(A00(3, 7, 45), logArray);
            jSONObject.put(A00(19, 10, 61), this.A02);
            synchronized (this.A01.A0D) {
                arrayList = new ArrayList(this.A01.A0D);
                this.A01.A0D.clear();
            }
            for (JD jd : arrayList) {
                logArray.put(A00(0, 0, 60) + jd.A00 + ';' + jd.A02 + ';' + jd.A01);
            }
            c01837y.A05(jSONObject);
            c01837y.A03(1);
            this.A00.A07().A9N(A00(10, 9, 82), C01827x.A2Q, c01837y);
        } catch (JSONException unused) {
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
