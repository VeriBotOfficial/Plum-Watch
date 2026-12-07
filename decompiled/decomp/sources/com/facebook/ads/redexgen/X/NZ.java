package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class NZ extends RelativeLayout {
    public static String[] A06 = {"GfXFZtEZk1NZfob7Kzf1xTq0EESlD7si", "ewzI1iE8tF5Z2B86REyPWWZDw7DKLBH9", "kOyZSgqEibXIKTIW7tLvn8rBuxcmsyDd", "XpDxTY", "v6DhXkGtrQWw75h", "XA27k4WXBENWs2k6KViFhCSGxV0pMN8g", "cLUj8uWE8C4NOcjwK2waVMiWyPuWQVsm", ""};
    public final int A00;
    public final LinearLayout A01;
    public final C0879aQ A02;
    public final YA A03;
    public final InterfaceC0417If A04;
    public final InterfaceC0501Lt A05;

    public NZ(YA ya, C0879aQ c0879aQ, InterfaceC0417If interfaceC0417If, InterfaceC0501Lt interfaceC0501Lt, int r8, int r9) {
        super(ya);
        this.A03 = ya;
        this.A02 = c0879aQ;
        this.A04 = interfaceC0417If;
        this.A05 = interfaceC0501Lt;
        this.A00 = r8;
        LinearLayout linearLayout = new LinearLayout(ya);
        this.A01 = linearLayout;
        A00();
        addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        setLayoutOrientation(r9);
    }

    private void A00() {
        int r6 = 0;
        while (true) {
            C0879aQ c0879aQ = this.A02;
            if (A06[4].length() != 15) {
                throw new RuntimeException();
            }
            String[] strArr = A06;
            strArr[6] = "6kBjYVyQvbEVjVKJKeawSG2VEKMXDcJL";
            strArr[5] = "aQimcOJmMOk7TFcbK4Cqi1kaRliNN4Qj";
            int i = c0879aQ.A0q();
            if (r6 < i) {
                T7 t7 = new T7(this.A03, this.A02.A0t(r6), this.A04, this.A05);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                layoutParams.weight = 1.0f;
                int r3 = T7.A0B;
                int r2 = T7.A0B;
                int r1 = T7.A0B;
                int i2 = T7.A0B;
                layoutParams.setMargins(r3, r2, r1, i2);
                t7.setLayoutParams(layoutParams);
                this.A01.addView(t7);
                r6++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setLayoutOrientation(configuration.orientation);
    }

    private void setLayoutOrientation(int r8) {
        if (r8 != 1) {
            this.A01.setOrientation(0);
            LinearLayout linearLayout = this.A01;
            int r4 = this.A00;
            linearLayout.setPadding(0, r4, 0, (int) (((double) r4) * 0.25d));
            return;
        }
        this.A01.setOrientation(1);
        LinearLayout linearLayout2 = this.A01;
        int r5 = this.A00;
        linearLayout2.setPadding(0, (int) (((double) r5) * 1.5d), 0, r5);
    }
}
