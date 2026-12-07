package com.facebook.ads.redexgen.X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import com.facebook.ads.internal.androidx.support.v4.view.ViewPager;
import com.facebook.ads.internal.androidx.support.v4.view.ViewPager$DecorView;
import com.facebook.ads.internal.androidx.support.v4.view.ViewPager$SavedState;
import com.facebook.ads.internal.util.parcelable.WrappedParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3V, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3V extends ViewGroup {
    public static byte[] A0u;
    public static String[] A0v = {"Pb5dMBpLoD8olSqqN3M1wt71s6WfJWWx", "mawes8eGWKEfT5kg0DwbKE", "yCX0UAcI", "nBGVAWTalDrx8Q3Q0HTp4hPpqgaJoZ5h", "", "", "gKpLqM1fc4CgqUT7jB7tIrf4xsKdVFyY", "wKHjR3FqXT8StRIGs0zAAfuJmbbhub4H"};
    public static final int[] A0w;
    public static final Interpolator A0x;
    public static final C3U A0y;
    public static final Comparator<C3N> A0z;
    public int A00;
    public AnonymousClass32 A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public int A0I;
    public int A0J;
    public int A0K;
    public int A0L;
    public int A0M;
    public int A0N;
    public int A0O;
    public int A0P;
    public int A0Q;
    public int A0R;
    public Drawable A0S;
    public Parcelable A0T;
    public VelocityTracker A0U;
    public EdgeEffect A0V;
    public EdgeEffect A0W;
    public Scroller A0X;
    public C3Q A0Y;
    public C3Q A0Z;
    public C3R A0a;
    public C3S A0b;
    public ClassLoader A0c;
    public ArrayList<View> A0d;
    public List<ViewPager.OnAdapterChangeListener> A0e;
    public List<C3Q> A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public boolean A0o;
    public boolean A0p;
    public final Rect A0q;
    public final C3N A0r;
    public final Runnable A0s;
    public final ArrayList<C3N> A0t;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 12
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private C3N A03() {
        int clientWidth = getClientWidth();
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f = clientWidth > 0 ? this.A0M / clientWidth : 0.0f;
        int r9 = -1;
        float f2 = 0.0f;
        float f3 = 0.0f;
        boolean z = true;
        C3N c3n = null;
        int r6 = 0;
        while (r6 < this.A0t.size()) {
            C3N c3n2 = this.A0t.get(r6);
            if (!z && c3n2.A02 != r9 + 1) {
                c3n2 = this.A0r;
                c3n2.A00 = f2 + f3 + f;
                c3n2.A02 = r9 + 1;
                c3n2.A01 = this.A01.A04(c3n2.A02);
                r6--;
            }
            f2 = c3n2.A00;
            float f4 = c3n2.A01 + f2 + f;
            if (!z) {
                String[] strArr = A0v;
                if (strArr[4].length() != strArr[5].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0v;
                strArr2[3] = "VrUwTTzuyHD2SkMMCenWDHvarMqbXCCI";
                strArr2[6] = "LX2NnyEsDXWEx3dFbPH8p7fzI1U1dTZ8";
                if (scrollX < f2) {
                    return c3n;
                }
            }
            if (scrollX >= f4) {
                int size = this.A0t.size() - 1;
                String[] strArr3 = A0v;
                if (strArr3[3].charAt(15) != strArr3[6].charAt(15)) {
                    A0v[2] = "sbP3P6ChvdnfvWI";
                    if (r6 != size) {
                        z = false;
                        r9 = c3n2.A02;
                        f3 = c3n2.A01;
                        c3n = c3n2;
                        r6++;
                    }
                } else {
                    A0v[1] = "kvGf4Zg53U8bz7GLeUNnCLzy4o";
                    if (r6 != size) {
                        z = false;
                        r9 = c3n2.A02;
                        f3 = c3n2.A01;
                        c3n = c3n2;
                        r6++;
                    }
                }
            }
            return c3n2;
        }
        return c3n;
    }

    public static String A08(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0u, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 104);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0C() {
        A0u = new byte[]{-99, -70, -69, -99, -62, -14, 3, 9, 7, 20, -62, 5, 14, 3, 21, 21, -36, -62, -48, 0, 17, 23, 21, 34, -48, 25, 20, -22, -48, -34, 14, 48, 45, 32, 42, 35, 43, 31, 50, 39, 33, -34, 31, 34, 31, 46, 50, 35, 48, -8, -34, -30, 54, 49, 49, -30, 53, 47, 35, 46, 46, -3, -30, 38, 39, 40, 35, 55, 46, 54, 43, 48, 41, -30, 54, 49, -30, -66, -78, -8, 1, 7, 0, -10, -52, -78, -69, -39, -26, -26, -25, -20, -104, -39, -36, -36, -104, -24, -39, -33, -35, -22, -104, -36, -35, -37, -25, -22, -104, -18, -31, -35, -17, -104, -36, -19, -22, -31, -26, -33, -104, -28, -39, -15, -25, -19, -20, -10, 9, 21, 25, 9, 23, 24, 9, 8, -60, 19, 10, 10, 23, 7, 22, 9, 9, 18, -60, 20, 5, 11, 9, -60, 16, 13, 17, 13, 24, -60, -10, 10, 7, -62, 3, 18, 18, 14, 11, 5, 3, 22, 11, 17, 16, -55, 21, -62, -14, 3, 9, 7, 20, -29, 6, 3, 18, 22, 7, 20, -62, 5, 10, 3, 16, 9, 7, 6, -62, 22, 10, 7, -62, 3, 6, 3, 18, 22, 7, 20, -55, 21, -62, 5, 17, 16, 22, 7, 16, 22, 21, -62, 25, 11, 22, 10, 17, 23, 22, -62, 5, 3, 14, 14, 11, 16, 9, -62, -14, 3, 9, 7, 20, -29, 6, 3, 18, 22, 7, 20, -59, 16, 17, 22, 11, 8, 27, -26, 3, 22, 3, -11, 7, 22, -27, 10, 3, 16, 9, 7, 6, -61, -62, -25, 26, 18, 7, 5, 22, 7, 6, -62, 3, 6, 3, 18, 22, 7, 20, -62, 11, 22, 7, 15, -62, 5, 17, 23, 16, 22, -36, -62, -19, 0, -4, 14, -25, -8, -2, -4, 9, 25, 42, 42, 39, 47, 11, 27, 42, 39, 36, 36, -40, 44, 42, 33, 29, 28, -40, 44, 39, -40, 30, 33, 38, 28, -40, 30, 39, 27, 45, 43, -40, 26, 25, 43, 29, 28, -40, 39, 38, -40, 38, 39, 38, -27, 27, 32, 33, 36, 28, -40, 27, 45, 42, 42, 29, 38, 44, -40, 30, 39, 27, 45, 43, 29, 28, -40, 46, 33, 29, 47, -40, 76, 75, 30, 65, 62, 77, 81, 66, 79, 32, 69, 62, 75, 68, 66, 65, 19, 18, -12, 5, 11, 9, -9, 7, 22, 19, 16, 16, 9, 8, -60, 8, 13, 8, -60, 18, 19, 24, -60, 7, 5, 16, 16, -60, 23, 25, 20, 9, 22, 7, 16, 5, 23, 23, -60, 13, 17, 20, 16, 9, 17, 9, 18, 24, 5, 24, 13, 19, 18, 85, 83, 66, 79, 84, 71, 80, 83, 78, 49, 66, 72, 70};
    }

    /* JADX WARN: Code duplicated, block: B:71:0x013a  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 17 out of bounds for length 17
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final void A0G(int r16) {
        String hexString;
        C3N c3n;
        float f;
        C3N c3nA04 = null;
        int r0 = this.A00;
        if (r0 != r16) {
            c3nA04 = A04(r0);
            this.A00 = r16;
        }
        if (this.A01 == null) {
            A0B();
            return;
        }
        if (this.A0o) {
            A0B();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        int r2 = this.A0L;
        int r10 = Math.max(0, this.A00 - r2);
        int r9 = this.A01.A05();
        int r8 = Math.min(r9 - 1, this.A00 + r2);
        if (r9 != this.A0G) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
                if (A0v[2].length() != 14) {
                    A0v[2] = "3cJ8G";
                }
                throw new RuntimeException();
            }
            throw new IllegalStateException(A08(158, 142, 58) + this.A0G + A08(77, 9, 42) + r9 + A08(18, 11, 72) + hexString + A08(4, 14, 58) + getClass() + A08(29, 22, 86) + this.A01.getClass());
        }
        C3N c3nA05 = null;
        if (A0v[2].length() != 14) {
            A0v[1] = "Tot0RAE";
            int r6 = 0;
            while (r6 < this.A0t.size()) {
                C3N c3n2 = this.A0t.get(r6);
                if (c3n2.A02 >= this.A00) {
                    if (c3n2.A02 != this.A00) {
                        break;
                    }
                    c3nA05 = c3n2;
                    break;
                }
                r6++;
            }
            if (c3nA05 == null && r9 > 0) {
                int r3 = this.A00;
                if (A0v[1].length() != 12) {
                    A0v[2] = "0";
                    c3nA05 = A05(r3, r6);
                } else {
                    String[] strArr = A0v;
                    strArr[4] = "";
                    strArr[5] = "";
                    c3nA05 = A05(r3, r6);
                }
            }
            if (c3nA05 != null) {
                float f2 = 0.0f;
                int r5 = r6 - 1;
                if (r5 >= 0) {
                    C3N c3n3 = this.A0t.get(r5);
                    String[] strArr2 = A0v;
                    if (strArr2[3].charAt(15) != strArr2[6].charAt(15)) {
                        A0v[1] = "VNMCyWdkMCax4jTa2KYBa9F64T8dlp";
                        c3n = c3n3;
                    }
                } else {
                    c3n = null;
                }
                int clientWidth = getClientWidth();
                float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - c3nA05.A01) + (getPaddingLeft() / clientWidth);
                for (int r4 = this.A00 - 1; r4 >= 0; r4--) {
                    if (f2 >= paddingLeft && r4 < r10) {
                        if (c3n == null) {
                            break;
                        }
                        if (r4 == c3n.A02 && !c3n.A04) {
                            this.A0t.remove(r5);
                            this.A01.A0B(this, r4, c3n.A03);
                            r5--;
                            r6--;
                            c3n = r5 >= 0 ? this.A0t.get(r5) : null;
                        }
                    } else if (c3n == null || r4 != c3n.A02) {
                        f2 += A05(r4, r5 + 1).A01;
                        r6++;
                        c3n = r5 >= 0 ? this.A0t.get(r5) : null;
                    } else {
                        f2 += c3n.A01;
                        String[] strArr3 = A0v;
                        if (strArr3[7].charAt(10) == strArr3[0].charAt(10)) {
                            String[] strArr4 = A0v;
                            strArr4[4] = "";
                            strArr4[5] = "";
                            r5--;
                            c3n = r5 >= 0 ? this.A0t.get(r5) : null;
                        }
                    }
                }
                float f3 = c3nA05.A01;
                int r11 = r6 + 1;
                if (f3 < 2.0f) {
                    C3N c3n4 = r11 < this.A0t.size() ? this.A0t.get(r11) : null;
                    if (clientWidth <= 0) {
                        f = 0.0f;
                    } else {
                        float paddingRight = getPaddingRight();
                        float f4 = clientWidth;
                        String[] strArr5 = A0v;
                        if (strArr5[4].length() != strArr5[5].length()) {
                            throw new RuntimeException();
                        }
                        String[] strArr6 = A0v;
                        strArr6[4] = "";
                        strArr6[5] = "";
                        f = (paddingRight / f4) + 2.0f;
                    }
                    for (int r7 = this.A00 + 1; r7 < r9; r7++) {
                        if (f3 >= f && r7 > r8) {
                            if (c3n4 == null) {
                                break;
                            }
                            if (r7 == c3n4.A02 && !c3n4.A04) {
                                this.A0t.remove(r11);
                                this.A01.A0B(this, r7, c3n4.A03);
                                c3n4 = r11 < this.A0t.size() ? this.A0t.get(r11) : null;
                            }
                        } else if (c3n4 == null || r7 != c3n4.A02) {
                            C3N c3nA06 = A05(r7, r11);
                            r11++;
                            f3 += c3nA06.A01;
                            c3n4 = r11 < this.A0t.size() ? this.A0t.get(r11) : null;
                        } else {
                            f3 += c3n4.A01;
                            r11++;
                            c3n4 = r11 < this.A0t.size() ? this.A0t.get(r11) : null;
                        }
                    }
                }
                A0Q(c3nA05, r6, c3nA04);
            }
            int childCount = getChildCount();
            for (int r12 = 0; r12 < childCount; r12++) {
                View childAt = getChildAt(r12);
                C3O c3o = (C3O) childAt.getLayoutParams();
                c3o.A01 = r12;
                if (!c3o.A05 && c3o.A00 == 0.0f) {
                    C3N c3nA07 = A07(childAt);
                    String[] strArr7 = A0v;
                    if (strArr7[7].charAt(10) == strArr7[0].charAt(10)) {
                        A0v[1] = "EEa7ILjnbFiKaMBJBW0FEjvS9loAIL";
                        if (c3nA07 != null) {
                            c3o.A00 = c3nA07.A01;
                            c3o.A02 = c3nA07.A02;
                        }
                    } else if (c3nA07 != null) {
                        c3o.A00 = c3nA07.A01;
                        c3o.A02 = c3nA07.A02;
                    }
                }
            }
            A0B();
            String[] strArr8 = A0v;
            if (strArr8[4].length() != strArr8[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr9 = A0v;
            strArr9[7] = "fAvJTe45YQ8jwRLJzle6w88GhXZAW5fe";
            strArr9[0] = "XHTmtVqtTM8ykl9XiQ4ZuPNQzfhQsr72";
            if (hasFocus()) {
                View viewFindFocus = findFocus();
                String[] strArr10 = A0v;
                if (strArr10[3].charAt(15) == strArr10[6].charAt(15)) {
                    throw new RuntimeException();
                }
                String[] strArr11 = A0v;
                strArr11[3] = "98nQxxcA6vj5924MyChW7mkeiNJnWKv2";
                strArr11[6] = "ju5RZqhAYuaQhiOPGNIJcLOaoEeV3OP8";
                C3N c3nA08 = viewFindFocus != null ? A06(viewFindFocus) : null;
                if (c3nA08 == null || c3nA08.A02 != this.A00) {
                    for (int r13 = 0; r13 < getChildCount(); r13++) {
                        View childAt2 = getChildAt(r13);
                        C3N c3nA09 = A07(childAt2);
                        if (c3nA09 != null && c3nA09.A02 == this.A00 && childAt2.requestFocus(2)) {
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 21 out of bounds for length 17
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final void A0J(int r14, int r15, int r16) {
        int scrollX;
        int r0;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.A0X;
        if ((scroller == null || scroller.isFinished()) ? false : true) {
            scrollX = this.A0l ? this.A0X.getCurrX() : this.A0X.getStartX();
            this.A0X.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int scrollY = getScrollY();
        int r10 = r14 - scrollX;
        int r11 = r15 - scrollY;
        if (r10 == 0 && r11 == 0) {
            A0R(false);
            A0f();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int r7 = clientWidth / 2;
        float fA00 = r7 + (r7 * A00(Math.min(1.0f, (Math.abs(r10) * 1.0f) / clientWidth)));
        int r1 = Math.abs(r16);
        if (r1 > 0) {
            float f = fA00 / r1;
            if (A0v[1].length() == 12) {
                throw new RuntimeException();
            }
            String[] strArr = A0v;
            strArr[4] = "";
            strArr[5] = "";
            r0 = Math.round(Math.abs(f) * 1000.0f) * 4;
        } else {
            r0 = (int) ((1.0f + (Math.abs(r10) / (this.A0M + (clientWidth * this.A01.A04(this.A00))))) * 100.0f);
        }
        int r12 = Math.min(r0, 600);
        this.A0l = false;
        this.A0X.startScroll(scrollX, scrollY, r10, r11, r12);
        C3H.A07(this);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList<View> arrayList) {
        C3N c3nA07;
        for (int r3 = 0; r3 < getChildCount(); r3++) {
            View childAt = getChildAt(r3);
            if (childAt.getVisibility() == 0 && (c3nA07 = A07(childAt)) != null && c3nA07.A02 == this.A00) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.view.View
    public void onMeasure(int r16, int r17) {
        C3O c3o;
        int r11;
        int r6;
        setMeasuredDimension(getDefaultSize(0, r16), getDefaultSize(0, r17));
        int measuredWidth = getMeasuredWidth();
        this.A0I = Math.min(measuredWidth / 10, this.A0E);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        for (int r4 = 0; r4 < childCount; r4++) {
            View childAt = getChildAt(r4);
            if (childAt.getVisibility() != 8) {
                C3O c3o2 = (C3O) childAt.getLayoutParams();
                if (A0v[1].length() == 12) {
                    throw new RuntimeException();
                }
                String[] strArr = A0v;
                strArr[4] = "";
                strArr[5] = "";
                if (c3o2 != null && c3o2.A05) {
                    int r7 = c3o2.A04 & 7;
                    int r1 = c3o2.A04 & 112;
                    int r12 = Integer.MIN_VALUE;
                    int r8 = Integer.MIN_VALUE;
                    boolean z = r1 == 48 || r1 == 80;
                    boolean z2 = r7 == 3 || r7 == 5;
                    if (z) {
                        r12 = 1073741824;
                    } else if (z2) {
                        r8 = 1073741824;
                    }
                    if (c3o2.width != -2) {
                        r12 = 1073741824;
                        r11 = c3o2.width != -1 ? c3o2.width : paddingLeft;
                    } else {
                        r11 = paddingLeft;
                    }
                    if (c3o2.height != -2) {
                        r8 = 1073741824;
                        if (c3o2.height != -1) {
                            r6 = c3o2.height;
                            if (A0v[1].length() != 12) {
                                A0v[1] = "VKsSzAx6pk9J5wmYrW5ACp";
                            }
                        } else {
                            r6 = measuredHeight;
                        }
                    } else {
                        r6 = measuredHeight;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(r11, r12), View.MeasureSpec.makeMeasureSpec(r6, r8));
                    if (z) {
                        measuredHeight -= childAt.getMeasuredHeight();
                    } else if (z2) {
                        paddingLeft -= childAt.getMeasuredWidth();
                    }
                }
            }
        }
        this.A0B = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.A0A = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.A0j = true;
        A0f();
        this.A0j = false;
        int childCount2 = getChildCount();
        for (int r5 = 0; r5 < childCount2; r5++) {
            View childAt2 = getChildAt(r5);
            if (childAt2.getVisibility() != 8 && ((c3o = (C3O) childAt2.getLayoutParams()) == null || !c3o.A05)) {
                float f = paddingLeft;
                String[] strArr2 = A0v;
                if (strArr2[4].length() != strArr2[5].length()) {
                    throw new RuntimeException();
                }
                A0v[1] = "11cm9STM7FlxGR3";
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * c3o.A00), 1073741824), this.A0A);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x010c  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 16 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        AnonymousClass32 anonymousClass32;
        if (this.A0h) {
            return true;
        }
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (anonymousClass32 = this.A01) == null || anonymousClass32.A05() == 0) {
            return false;
        }
        if (this.A0U == null) {
            this.A0U = VelocityTracker.obtain();
        }
        this.A0U.addMovement(motionEvent);
        boolean zA0U = false;
        switch (motionEvent.getAction() & 255) {
            case 0:
                this.A0X.abortAnimation();
                this.A0o = false;
                A0f();
                float x = motionEvent.getX();
                this.A03 = x;
                this.A05 = x;
                float y = motionEvent.getY();
                this.A04 = y;
                this.A06 = y;
                this.A08 = motionEvent.getPointerId(0);
                break;
            case 1:
                if (this.A0k) {
                    VelocityTracker velocityTracker = this.A0U;
                    velocityTracker.computeCurrentVelocity(1000, this.A0J);
                    int xVelocity = (int) velocityTracker.getXVelocity(this.A08);
                    this.A0o = true;
                    int clientWidth = getClientWidth();
                    int scrollX = getScrollX();
                    C3N c3nA03 = A03();
                    A0O(A01(c3nA03.A02, ((scrollX / clientWidth) - c3nA03.A00) / (c3nA03.A01 + (this.A0M / clientWidth)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.A08)) - this.A03)), true, true, xVelocity);
                    zA0U = A0U();
                }
                break;
            case 2:
                if (!this.A0k) {
                    int r1 = motionEvent.findPointerIndex(this.A08);
                    if (r1 != -1) {
                        float x2 = motionEvent.getX(r1);
                        float fAbs = Math.abs(x2 - this.A05);
                        float y2 = motionEvent.getY(r1);
                        float fAbs2 = Math.abs(y2 - this.A06);
                        if (fAbs > this.A0R && fAbs > fAbs2) {
                            this.A0k = true;
                            A0T(true);
                            float f = this.A03;
                            this.A05 = x2 - f > 0.0f ? f + this.A0R : f - this.A0R;
                            this.A06 = y2;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                        if (this.A0k) {
                            zA0U = false | A0X(motionEvent.getX(motionEvent.findPointerIndex(this.A08)));
                        }
                    } else {
                        zA0U = A0U();
                    }
                } else if (this.A0k) {
                    zA0U = false | A0X(motionEvent.getX(motionEvent.findPointerIndex(this.A08)));
                }
                break;
            case 3:
                if (this.A0k) {
                    A0M(this.A00, true, 0, false);
                    zA0U = A0U();
                }
                break;
            case 5:
                int actionIndex = motionEvent.getActionIndex();
                this.A05 = motionEvent.getX(actionIndex);
                this.A08 = motionEvent.getPointerId(actionIndex);
                break;
            case 6:
                A0P(motionEvent);
                this.A05 = motionEvent.getX(motionEvent.findPointerIndex(this.A08));
                break;
        }
        if (zA0U) {
            C3H.A07(this);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.facebook.ads.redexgen.X.3U] */
    static {
        A0C();
        A0w = new int[]{R.attr.layout_gravity};
        A0z = new Comparator<C3N>() { // from class: com.facebook.ads.redexgen.X.3J
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final int compare(C3N c3n, C3N c3n2) {
                return c3n.A02 - c3n2.A02;
            }
        };
        A0x = new Interpolator() { // from class: com.facebook.ads.redexgen.X.3K
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };
        A0y = new Comparator<View>() { // from class: com.facebook.ads.redexgen.X.3U
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final int compare(View view, View view2) {
                C3O c3o = (C3O) view.getLayoutParams();
                C3O c3o2 = (C3O) view2.getLayoutParams();
                if (c3o.A05 != c3o2.A05) {
                    return c3o.A05 ? 1 : -1;
                }
                return c3o.A02 - c3o2.A02;
            }
        };
    }

    public C3V(Context context) {
        super(context);
        this.A0t = new ArrayList<>();
        this.A0r = new C3N();
        this.A0q = new Rect();
        this.A0O = -1;
        this.A0T = null;
        this.A0c = null;
        this.A02 = -3.4028235E38f;
        this.A07 = Float.MAX_VALUE;
        this.A0L = 1;
        this.A08 = -1;
        this.A0i = true;
        this.A0n = false;
        this.A0s = new Runnable() { // from class: com.facebook.ads.redexgen.X.3L
            @Override // java.lang.Runnable
            public final void run() {
                this.A00.setScrollState(0);
                this.A00.A0f();
            }
        };
        this.A0P = 0;
        A0D();
    }

    private final float A00(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    private int A01(int r4, float f, int r6, int r7) {
        if (Math.abs(r7) > this.A0H && Math.abs(r6) > this.A0K) {
            if (r6 <= 0) {
                r4++;
            }
        } else {
            int targetPage = this.A00;
            float truncator = r4 >= targetPage ? 0.4f : 0.6f;
            r4 = ((int) (f + truncator)) + r4;
        }
        int targetPage2 = this.A0t.size();
        if (targetPage2 > 0) {
            C3N lastItem = this.A0t.get(0);
            ArrayList<C3N> arrayList = this.A0t;
            int targetPage3 = arrayList.size();
            C3N c3n = arrayList.get(targetPage3 - 1);
            int r1 = lastItem.A02;
            int targetPage4 = c3n.A02;
            return Math.max(r1, Math.min(r4, targetPage4));
        }
        return r4;
    }

    private Rect A02(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private final C3N A04(int r4) {
        for (int r2 = 0; r2 < i; r2++) {
            C3N ii = this.A0t.get(r2);
            int i = ii.A02;
            if (i == r4) {
                return ii;
            }
        }
        return null;
    }

    private final C3N A05(int r3, int r4) {
        C3N c3n = new C3N();
        c3n.A02 = r3;
        c3n.A03 = this.A01.A08(this, r3);
        c3n.A01 = this.A01.A04(r3);
        if (r4 < 0 || r4 >= this.A0t.size()) {
            this.A0t.add(c3n);
        } else {
            this.A0t.add(r4, c3n);
        }
        return c3n;
    }

    private final C3N A06(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent != this) {
                if (parent == null || !(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } else {
                return A07(view);
            }
        }
    }

    private final C3N A07(View view) {
        for (int r3 = 0; r3 < i; r3++) {
            C3N c3n = this.A0t.get(r3);
            if (this.A01.A0C(view, c3n.A03)) {
                return c3n;
            }
        }
        String[] strArr = A0v;
        if (strArr[4].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        A0v[1] = "T6ty";
        return null;
    }

    private void A09() {
        this.A0k = false;
        this.A0m = false;
        VelocityTracker velocityTracker = this.A0U;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            String[] strArr = A0v;
            if (strArr[7].charAt(10) != strArr[0].charAt(10)) {
                throw new RuntimeException();
            }
            A0v[1] = "yoRarqzFlsm2scdQtgnfRphmjo";
            this.A0U = null;
        }
    }

    private void A0A() {
        int r1 = 0;
        while (r1 < i) {
            if (!((C3O) getChildAt(r1).getLayoutParams()).A05) {
                removeViewAt(r1);
                r1--;
            }
            r1++;
        }
    }

    private void A0B() {
        if (this.A0F != 0) {
            ArrayList<View> arrayList = this.A0d;
            if (arrayList == null) {
                this.A0d = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int r2 = 0; r2 < childCount; r2++) {
                this.A0d.add(getChildAt(r2));
            }
            Collections.sort(this.A0d, A0y);
        }
    }

    private final void A0D() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.A0X = new Scroller(context, A0x);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.A0R = viewConfiguration.getScaledPagingTouchSlop();
        this.A0K = (int) (400.0f * f);
        this.A0J = viewConfiguration.getScaledMaximumFlingVelocity();
        this.A0V = new EdgeEffect(context);
        this.A0W = new EdgeEffect(context);
        this.A0H = (int) (25.0f * f);
        this.A0C = (int) (2.0f * f);
        this.A0E = (int) (16.0f * f);
        C3H.A0B(this, new ZN(this));
        if (C3H.A00(this) == 0) {
            C3H.A09(this, 1);
        }
        C3H.A0C(this, new ZO(this));
    }

    private void A0E(int r4) {
        C3Q c3q = this.A0Z;
        List<C3Q> list = this.A0f;
        if (list != null) {
            int i = list.size();
            for (int r2 = 0; r2 < i; r2++) {
                this.A0f.get(r2);
            }
        }
        C3Q c3q2 = this.A0Y;
    }

    private void A0F(int r4) {
        C3Q c3q = this.A0Z;
        List<C3Q> list = this.A0f;
        if (list != null) {
            int i = list.size();
            for (int r2 = 0; r2 < i; r2++) {
                this.A0f.get(r2);
            }
        }
        C3Q c3q2 = this.A0Y;
    }

    private void A0H(int r4, float f, int r6) {
        C3Q c3q = this.A0Z;
        List<C3Q> list = this.A0f;
        if (list != null) {
            int i = list.size();
            for (int r2 = 0; r2 < i; r2++) {
                this.A0f.get(r2);
            }
        }
        C3Q c3q2 = this.A0Y;
    }

    private final void A0I(int childLeft, float f, int r12) {
        int paddingLeft;
        if (this.A0D > 0) {
            int hgrav = getScrollX();
            int i = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int paddingLeft2 = A0v[1].length();
            if (paddingLeft2 == 12) {
                throw new RuntimeException();
            }
            String[] strArr = A0v;
            strArr[3] = "hSwONVQ9BwzgmNPK4tziO3X6uj4eQvsQ";
            strArr[6] = "gKhZoL4mhYlFRC9fFMXnjqdiW6EOuKfZ";
            int width = getWidth();
            int childCount = getChildCount();
            for (int width2 = 0; width2 < childCount; width2++) {
                View childAt = getChildAt(width2);
                C3O c3o = (C3O) childAt.getLayoutParams();
                if (c3o.A05) {
                    int scrollX = c3o.A04;
                    switch (scrollX & 7) {
                        case 1:
                            int scrollX2 = childAt.getMeasuredWidth();
                            paddingLeft = Math.max((width - scrollX2) / 2, i);
                            break;
                        case 2:
                        case 4:
                        default:
                            paddingLeft = i;
                            break;
                        case 3:
                            paddingLeft = i;
                            int scrollX3 = childAt.getWidth();
                            i += scrollX3;
                            break;
                        case 5:
                            int paddingLeft3 = width - paddingRight;
                            int scrollX4 = childAt.getMeasuredWidth();
                            paddingLeft = paddingLeft3 - scrollX4;
                            int scrollX5 = childAt.getMeasuredWidth();
                            paddingRight += scrollX5;
                            break;
                    }
                    int scrollX6 = childAt.getLeft();
                    int paddingLeft4 = (paddingLeft + hgrav) - scrollX6;
                    if (paddingLeft4 != 0) {
                        childAt.offsetLeftAndRight(paddingLeft4);
                    }
                }
            }
        }
        A0H(childLeft, f, r12);
        if (this.A0a != null) {
            getScrollX();
            int childCount2 = getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = getChildAt(i2);
                if (!((C3O) childAt2.getLayoutParams()).A05) {
                    childAt2.getLeft();
                    getClientWidth();
                    throw new NullPointerException(A08(450, 13, 121));
                }
            }
        }
        this.A0g = true;
    }

    private void A0K(int r5, int r6, int r7, int r8) {
        if (r6 > 0) {
            ArrayList<C3N> arrayList = this.A0t;
            String[] strArr = A0v;
            if (strArr[7].charAt(10) != strArr[0].charAt(10)) {
                throw new RuntimeException();
            }
            A0v[1] = "xS6wP2kv8Ukjp2mlI4OFB7EI";
            if (!arrayList.isEmpty()) {
                boolean zIsFinished = this.A0X.isFinished();
                if (A0v[1].length() == 12) {
                    throw new RuntimeException();
                }
                A0v[2] = "M3IvNYMGgF0qb538wmgDMK0nNkgqAt";
                if (!zIsFinished) {
                    this.A0X.setFinalX(getCurrentItem() * getClientWidth());
                    return;
                }
                int paddingLeft = ((r5 - getPaddingLeft()) - getPaddingRight()) + r7;
                int widthWithMargin = getPaddingLeft();
                int r9 = r6 - widthWithMargin;
                int widthWithMargin2 = getPaddingRight();
                int r10 = (r9 - widthWithMargin2) + r8;
                int widthWithMargin3 = getScrollX();
                int oldWidthWithMargin = (int) (paddingLeft * (widthWithMargin3 / r10));
                int widthWithMargin4 = getScrollY();
                scrollTo(oldWidthWithMargin, widthWithMargin4);
                return;
            }
        }
        C3N ii = A04(this.A00);
        float scrollOffset = ii != null ? Math.min(ii.A00, this.A07) : 0.0f;
        int paddingLeft2 = (int) (((r5 - getPaddingLeft()) - getPaddingRight()) * scrollOffset);
        if (paddingLeft2 != getScrollX()) {
            A0R(false);
            scrollTo(paddingLeft2, getScrollY());
        }
    }

    private final void A0L(int r2, boolean z) {
        this.A0o = false;
        A0N(r2, z, false);
    }

    private void A0M(int r6, boolean z, int r8, boolean z2) {
        C3N c3nA04 = A04(r6);
        int clientWidth = 0;
        if (c3nA04 != null) {
            clientWidth = (int) (getClientWidth() * Math.max(this.A02, Math.min(c3nA04.A00, this.A07)));
        }
        int destX = A0v[2].length();
        if (destX == 14) {
            throw new RuntimeException();
        }
        String[] strArr = A0v;
        strArr[3] = "qWyJthdIKprwmupmlWytZXkwKuTz6nwm";
        strArr[6] = "fDmSwMvEmt93O90vXMKXMmFP8biUMO95";
        if (z) {
            A0J(clientWidth, 0, r8);
            if (z2) {
                A0E(r6);
                return;
            }
            return;
        }
        if (z2) {
            A0E(r6);
        }
        A0R(false);
        scrollTo(clientWidth, 0);
        A0Z(clientWidth);
    }

    private final void A0N(int r2, boolean z, boolean z2) {
        A0O(r2, z, z2, 0);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:32:0x0070 A[LOOP:0: B:30:0x0068->B:32:0x0070, LOOP_END] */
    private final void A0O(int r7, boolean z, boolean z2, int r10) {
        int r1;
        AnonymousClass32 anonymousClass32 = this.A01;
        if (anonymousClass32 == null || anonymousClass32.A05() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z2 && this.A00 == r7 && this.A0t.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (r7 < 0) {
            r7 = 0;
        } else if (r7 >= this.A01.A05()) {
            r7 = this.A01.A05() - 1;
        }
        int r2 = this.A0L;
        int r5 = this.A00;
        if (r7 <= r5 + r2) {
            int r6 = r5 - r2;
            String[] strArr = A0v;
            if (strArr[7].charAt(10) != strArr[0].charAt(10)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0v;
            strArr2[3] = "HdD8kb8A1NTv0LjA3C8pNf8B8Uhf5Rjf";
            strArr2[6] = "hEPxY7plOgAB5ujpSYVhyDABeqG0KedF";
            if (r7 < r6) {
                for (r1 = 0; r1 < this.A0t.size(); r1++) {
                    this.A0t.get(r1).A04 = true;
                }
            }
        } else {
            while (r1 < this.A0t.size()) {
                this.A0t.get(r1).A04 = true;
            }
        }
        boolean z3 = this.A00 != r7;
        boolean dispatchSelected = this.A0i;
        if (dispatchSelected) {
            this.A00 = r7;
            if (z3) {
                A0E(r7);
            }
            requestLayout();
            return;
        }
        A0G(r7);
        A0M(r7, z, r10, z3);
    }

    private void A0P(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        int pointerId = motionEvent.getPointerId(actionIndex);
        int pointerIndex = this.A08;
        if (pointerId == pointerIndex) {
            int r3 = actionIndex == 0 ? 1 : 0;
            this.A05 = motionEvent.getX(r3);
            String[] strArr = A0v;
            String str = strArr[4];
            String str2 = strArr[5];
            int pointerId2 = str.length();
            int pointerIndex2 = str2.length();
            if (pointerId2 != pointerIndex2) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0v;
            strArr2[4] = "";
            strArr2[5] = "";
            int pointerIndex3 = motionEvent.getPointerId(r3);
            this.A08 = pointerIndex3;
            VelocityTracker velocityTracker = this.A0U;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x018b  */
    private void A0Q(C3N c3n, int r14, C3N c3n2) {
        float offset;
        float f;
        C3N c3n3;
        C3N c3n4;
        int r11 = this.A01.A05();
        int width = getClientWidth();
        if (width > 0) {
            int N = this.A0M;
            offset = N / width;
        } else {
            offset = 0.0f;
        }
        if (c3n2 != null) {
            int width2 = c3n2.A02;
            int N2 = c3n.A02;
            if (width2 < N2) {
                int r5 = 0;
                float fA04 = c3n2.A00 + c3n2.A01 + offset;
                int r6 = width2 + 1;
                while (r6 <= N) {
                    int N3 = this.A0t.size();
                    if (r5 >= N3) {
                        break;
                    }
                    C3N c3n5 = this.A0t.get(r5);
                    while (true) {
                        c3n4 = c3n5;
                        int N4 = c3n4.A02;
                        if (r6 <= N4) {
                            break;
                        }
                        int N5 = this.A0t.size();
                        if (r5 >= N5 - 1) {
                            break;
                        }
                        r5++;
                        c3n5 = this.A0t.get(r5);
                    }
                    while (r6 < N) {
                        AnonymousClass32 anonymousClass32 = this.A01;
                        if (A0v[2].length() == 14) {
                            throw new RuntimeException();
                        }
                        A0v[2] = "unjnr1JPHveRA3A";
                        fA04 += anonymousClass32.A04(r6) + offset;
                        r6++;
                    }
                    c3n4.A00 = fA04;
                    fA04 += c3n4.A01 + offset;
                    r6++;
                }
            } else {
                int N6 = c3n.A02;
                if (width2 > N6) {
                    int N7 = this.A0t.size();
                    int r7 = N7 - 1;
                    float fA05 = c3n2.A00;
                    int r8 = width2 - 1;
                    while (r8 >= N && r7 >= 0) {
                        C3N c3n6 = this.A0t.get(r7);
                        while (true) {
                            c3n3 = c3n6;
                            int N8 = c3n3.A02;
                            if (r8 >= N8 || r7 <= 0) {
                                break;
                            }
                            r7--;
                            c3n6 = this.A0t.get(r7);
                        }
                        while (true) {
                            int r9 = c3n3.A02;
                            String[] strArr = A0v;
                            String str = strArr[4];
                            String str2 = strArr[5];
                            int width3 = str.length();
                            int N9 = str2.length();
                            if (width3 == N9) {
                                A0v[2] = "eK1wjFwqyv9CJUk";
                                if (r8 <= r9) {
                                    break;
                                }
                                fA05 -= this.A01.A04(r8) + offset;
                                r8--;
                            } else {
                                A0v[1] = "tUoZSKhLB59JJ";
                                if (r8 <= r9) {
                                    break;
                                }
                                fA05 -= this.A01.A04(r8) + offset;
                                r8--;
                            }
                        }
                        fA05 -= c3n3.A01 + offset;
                        c3n3.A00 = fA05;
                        r8--;
                    }
                }
            }
        }
        int i = this.A0t.size();
        float offset2 = c3n.A00;
        int N10 = c3n.A02;
        int pos = N10 - 1;
        int N11 = c3n.A02;
        this.A02 = N11 == 0 ? c3n.A00 : -3.4028235E38f;
        int N12 = r11 - 1;
        if (c3n.A02 == N12) {
            f = (c3n.A00 + c3n.A01) - 1.0f;
        } else {
            f = Float.MAX_VALUE;
        }
        this.A07 = f;
        int itemCount = r14 - 1;
        while (itemCount >= 0) {
            C3N c3n7 = this.A0t.get(itemCount);
            while (pos > N) {
                offset2 -= this.A01.A04(pos) + offset;
                pos--;
            }
            offset2 -= c3n7.A01 + offset;
            c3n7.A00 = offset2;
            int N13 = c3n7.A02;
            if (N13 == 0) {
                this.A02 = offset2;
            }
            itemCount--;
            pos--;
        }
        float fA06 = c3n.A00 + c3n.A01 + offset;
        int N14 = c3n.A02;
        int r10 = N14 + 1;
        int r12 = r14 + 1;
        while (r12 < i) {
            C3N c3n8 = this.A0t.get(r12);
            while (r10 < N) {
                fA06 += this.A01.A04(r10) + offset;
                r10++;
            }
            int r13 = c3n8.A02;
            if (A0v[2].length() != 14) {
                String[] strArr2 = A0v;
                strArr2[3] = "LKMrFShf3NXE5XfaxsCGHUW3hns0S8Wh";
                strArr2[6] = "xptjAJKkekqR5TDnJjimQZvUd22mQJJ9";
                int N15 = r11 - 1;
                if (r13 == N15) {
                    this.A07 = (c3n8.A01 + fA06) - 1.0f;
                }
            } else {
                int N16 = r11 - 1;
                if (r13 == N16) {
                    this.A07 = (c3n8.A01 + fA06) - 1.0f;
                }
            }
            c3n8.A00 = fA06;
            fA06 += c3n8.A01 + offset;
            r12++;
            r10++;
        }
        this.A0n = false;
    }

    private void A0R(boolean z) {
        boolean z2 = this.A0P == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            boolean needPopulate = this.A0X.isFinished();
            if (!needPopulate) {
                this.A0X.abortAnimation();
                if (A0v[1].length() == 12) {
                    throw new RuntimeException();
                }
                A0v[1] = "La7";
                int scrollX = getScrollX();
                int oldX = getScrollY();
                int currX = this.A0X.getCurrX();
                int currY = this.A0X.getCurrY();
                if (scrollX != currX || oldX != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        A0Z(currX);
                    }
                }
            }
        }
        this.A0o = false;
        for (int r2 = 0; r2 < this.A0t.size(); r2++) {
            C3N c3n = this.A0t.get(r2);
            boolean needPopulate2 = c3n.A04;
            if (needPopulate2) {
                z2 = true;
                c3n.A04 = false;
            }
        }
        if (z2) {
            if (z) {
                C3H.A0D(this, this.A0s);
            } else {
                this.A0s.run();
            }
        }
    }

    private void A0S(boolean z) {
        int layerType;
        int childCount = getChildCount();
        for (int r3 = 0; r3 < childCount; r3++) {
            if (z) {
                layerType = this.A0N;
            } else {
                layerType = 0;
            }
            getChildAt(r3).setLayerType(layerType, null);
        }
    }

    private void A0T(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    private boolean A0U() {
        this.A08 = -1;
        A09();
        this.A0V.onRelease();
        this.A0W.onRelease();
        return this.A0V.isFinished() || this.A0W.isFinished();
    }

    private final boolean A0V() {
        int r1 = this.A00;
        if (r1 > 0) {
            A0L(r1 - 1, true);
            return true;
        }
        return false;
    }

    private final boolean A0W() {
        AnonymousClass32 anonymousClass32 = this.A01;
        if (anonymousClass32 != null && this.A00 < anonymousClass32.A05() - 1) {
            A0L(this.A00 + 1, true);
            return true;
        }
        if (A0v[2].length() == 14) {
            throw new RuntimeException();
        }
        String[] strArr = A0v;
        strArr[7] = "AXA5EDUbYu85ntxkUdYhY3hIIlQIUQar";
        strArr[0] = "7HhQN1X94o8BEMOAnE9vO9t08zapWTmy";
        return false;
    }

    private boolean A0X(float f) {
        boolean z = false;
        float f2 = this.A05 - f;
        this.A05 = f;
        float scrollX = getScrollX() + f2;
        int clientWidth = getClientWidth();
        float oldScrollX = clientWidth;
        float oldScrollX2 = oldScrollX * this.A02;
        float leftBound = clientWidth;
        float leftBound2 = leftBound * this.A07;
        boolean rightAbsolute = true;
        boolean leftAbsolute = true;
        C3N c3n = this.A0t.get(0);
        ArrayList<C3N> arrayList = this.A0t;
        C3N c3n2 = arrayList.get(arrayList.size() - 1);
        if (c3n.A02 != 0) {
            rightAbsolute = false;
            float oldScrollX3 = c3n.A00;
            if (A0v[1].length() == 12) {
                throw new RuntimeException();
            }
            A0v[1] = "a";
            oldScrollX2 = oldScrollX3 * clientWidth;
        }
        if (c3n2.A02 != this.A01.A05() - 1) {
            leftAbsolute = false;
            float leftBound3 = c3n2.A00;
            leftBound2 = leftBound3 * clientWidth;
        }
        if (scrollX < oldScrollX2) {
            if (rightAbsolute) {
                this.A0V.onPull(Math.abs(oldScrollX2 - scrollX) / clientWidth);
                z = true;
            }
            scrollX = oldScrollX2;
        } else if (scrollX > leftBound2) {
            if (leftAbsolute) {
                EdgeEffect edgeEffect = this.A0W;
                float oldScrollX4 = Math.abs(scrollX - leftBound2);
                float deltaX = clientWidth;
                String[] strArr = A0v;
                if (strArr[4].length() != strArr[5].length()) {
                    edgeEffect.onPull(oldScrollX4 / deltaX);
                    z = true;
                } else {
                    A0v[1] = "TwKB2lBmR";
                    edgeEffect.onPull(oldScrollX4 / deltaX);
                    z = true;
                }
            }
            scrollX = leftBound2;
        }
        this.A05 += scrollX - ((int) scrollX);
        scrollTo((int) scrollX, getScrollY());
        A0Z((int) scrollX);
        return z;
    }

    private final boolean A0Y(float f, float f2) {
        if (f >= this.A0I || f2 <= 0.0f) {
            if (f > getWidth() - this.A0I) {
                if (A0v[2].length() == 14) {
                    throw new RuntimeException();
                }
                String[] strArr = A0v;
                strArr[3] = "LoLbwLodEQ0RZhoADzk4YxqyeMxGbPNe";
                strArr[6] = "uXFtlpuRRgamX4n9Zkql1HjWorEkSQ7b";
                if (f2 < 0.0f) {
                }
            }
            return false;
        }
        return true;
    }

    private boolean A0Z(int r10) {
        int size = this.A0t.size();
        String strA08 = A08(397, 53, 60);
        if (size == 0) {
            if (this.A0i) {
                return false;
            }
            this.A0g = false;
            A0I(0, 0.0f, 0);
            String[] strArr = A0v;
            if (strArr[4].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            A0v[2] = "c3ramapljB1reDSufYjA";
            if (this.A0g) {
                return false;
            }
            throw new IllegalStateException(strA08);
        }
        C3N c3nA03 = A03();
        int currentPage = getClientWidth();
        int r0 = this.A0M;
        int r2 = c3nA03.A02;
        float f = ((r10 / currentPage) - c3nA03.A00) / (c3nA03.A01 + (r0 / currentPage));
        this.A0g = false;
        A0I(r2, f, (int) ((currentPage + r0) * f));
        if (this.A0g) {
            return true;
        }
        throw new IllegalStateException(strA08);
    }

    private final boolean A0a(int r6) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        } else if (viewFindFocus != null) {
            boolean z = false;
            for (ViewParent parent = viewFindFocus.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                if (parent == this) {
                    z = true;
                    break;
                }
            }
            if (!z) {
                StringBuilder sb = new StringBuilder();
                sb.append(viewFindFocus.getClass().getSimpleName());
                for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                    sb.append(A08(0, 4, 21)).append(parent2.getClass().getSimpleName());
                }
                Log.e(A08(300, 9, 47), A08(309, 72, 80) + sb.toString());
                viewFindFocus = null;
            }
        }
        boolean zA0V = false;
        View nextFocused = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, r6);
        if (nextFocused != null && nextFocused != viewFindFocus) {
            if (r6 == 17) {
                zA0V = (viewFindFocus == null || A02(this.A0q, nextFocused).left < A02(this.A0q, viewFindFocus).left) ? nextFocused.requestFocus() : A0V();
            } else if (r6 == 66) {
                zA0V = (viewFindFocus == null || A02(this.A0q, nextFocused).left > A02(this.A0q, viewFindFocus).left) ? nextFocused.requestFocus() : A0W();
            }
        } else if (r6 == 17 || r6 == 1) {
            zA0V = A0V();
        } else if (r6 == 66 || r6 == 2) {
            zA0V = A0W();
        }
        if (zA0V) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(r6));
        }
        return zA0V;
    }

    private final boolean A0b(KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        switch (keyEvent.getKeyCode()) {
            case 21:
                boolean handled = keyEvent.hasModifiers(2);
                if (handled) {
                    return A0V();
                }
                return A0a(17);
            case 22:
                boolean zHasModifiers = keyEvent.hasModifiers(2);
                String[] strArr = A0v;
                if (strArr[4].length() != strArr[5].length()) {
                    throw new RuntimeException();
                }
                A0v[1] = "lC1XoLB2bpdljamdt6Vm";
                if (zHasModifiers) {
                    return A0W();
                }
                return A0a(66);
            case 61:
                boolean handled2 = keyEvent.hasNoModifiers();
                if (handled2) {
                    return A0a(2);
                }
                boolean handled3 = keyEvent.hasModifiers(1);
                if (!handled3) {
                    return false;
                }
                return A0a(1);
            default:
                return false;
        }
    }

    public static boolean A0c(View view) {
        return view.getClass().getAnnotation(ViewPager$DecorView.class) != null;
    }

    private final boolean A0d(View view, boolean z, int r17, int r18, int r19) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int i = view.getScrollX();
            int count = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (r18 + i >= childAt.getLeft() && r18 + i < childAt.getRight() && r19 + count >= childAt.getTop() && r19 + count < childAt.getBottom()) {
                    int left = (r18 + i) - childAt.getLeft();
                    int r13 = r19 + count;
                    if (A0v[1].length() == 12) {
                        throw new RuntimeException();
                    }
                    String[] strArr = A0v;
                    strArr[4] = "";
                    strArr[5] = "";
                    if (A0d(childAt, true, r17, left, r13 - childAt.getTop())) {
                        return true;
                    }
                }
            }
        }
        return z && view.canScrollHorizontally(-r17);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    public final void A0e() {
        boolean z;
        int r3 = this.A01.A05();
        this.A0G = r3;
        int size = this.A0t.size();
        int adapterCount = this.A0L;
        if (size < (adapterCount * 2) + 1) {
            int adapterCount2 = this.A0t.size();
            if (adapterCount2 < r3) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        int i = this.A00;
        boolean z2 = false;
        int newCurrItem = 0;
        while (newCurrItem < adapterCount) {
            C3N c3n = this.A0t.get(newCurrItem);
            int r7 = this.A01.A06(c3n.A03);
            if (r7 != -1) {
                if (r7 == -2) {
                    this.A0t.remove(newCurrItem);
                    newCurrItem--;
                    if (!z2) {
                        z2 = true;
                    }
                    this.A01.A0B(this, c3n.A02, c3n.A03);
                    z = true;
                    int r1 = this.A00;
                    int adapterCount3 = c3n.A02;
                    if (r1 == adapterCount3) {
                        int adapterCount4 = r3 - 1;
                        i = Math.max(0, Math.min(this.A00, adapterCount4));
                        z = true;
                    }
                } else {
                    int adapterCount5 = c3n.A02;
                    if (adapterCount5 != r7) {
                        int r2 = c3n.A02;
                        int adapterCount6 = this.A00;
                        if (r2 == adapterCount6) {
                            i = r7;
                        }
                        c3n.A02 = r7;
                        z = true;
                    }
                }
            }
            newCurrItem++;
        }
        Collections.sort(this.A0t, A0z);
        if (z) {
            int childCount = getChildCount();
            for (int newCurrItem2 = 0; newCurrItem2 < childCount; newCurrItem2++) {
                C3O c3o = (C3O) getChildAt(newCurrItem2).getLayoutParams();
                if (!c3o.A05) {
                    c3o.A00 = 0.0f;
                }
            }
            A0N(i, false, true);
            if (A0v[2].length() == 14) {
                throw new RuntimeException();
            }
            A0v[2] = "iBz2AIJ6C";
            requestLayout();
        }
    }

    public final void A0f() {
        A0G(this.A00);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int r8, int r9) {
        C3N c3nA07;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int r3 = 0; r3 < focusableCount; r3++) {
                View childAt = getChildAt(r3);
                int focusableCount = childAt.getVisibility();
                if (focusableCount == 0 && (c3nA07 = A07(childAt)) != null) {
                    int descendantFocusability2 = c3nA07.A02;
                    int focusableCount2 = this.A00;
                    if (descendantFocusability2 == focusableCount2) {
                        childAt.addFocusables(arrayList, r8, r9);
                    }
                }
            }
        }
        if (descendantFocusability == 262144) {
            int focusableCount3 = arrayList.size();
            if (size != focusableCount3) {
                return;
            }
        }
        if (!isFocusable()) {
            return;
        }
        int descendantFocusability3 = r9 & 1;
        if ((descendantFocusability3 != 1 || !isInTouchMode() || isFocusableInTouchMode()) && arrayList != null) {
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int r5, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C3O c3o = (C3O) layoutParams;
        c3o.A05 |= A0c(view);
        if (this.A0j) {
            if (c3o == null || !c3o.A05) {
                c3o.A03 = true;
                if (A0v[2].length() == 14) {
                    throw new RuntimeException();
                }
                A0v[1] = "XL6oa3uLuKs2IOpHyjfCXdHiJnTalh";
                addViewInLayout(view, r5, layoutParams);
                return;
            }
            throw new IllegalStateException(A08(86, 41, 16));
        }
        super.addView(view, r5, layoutParams);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int r5) {
        if (this.A01 == null) {
            return false;
        }
        int width = getClientWidth();
        int scrollX = getScrollX();
        if (r5 < 0) {
            return scrollX > ((int) (((float) width) * this.A02));
        }
        return r5 > 0 && scrollX < ((int) (((float) width) * this.A07));
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C3O) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.A0l = true;
        if (!this.A0X.isFinished() && this.A0X.computeScrollOffset()) {
            int scrollX = getScrollX();
            int y = getScrollY();
            int x = this.A0X.getCurrX();
            int oldY = this.A0X.getCurrY();
            if (scrollX != x || y != oldY) {
                scrollTo(x, oldY);
                if (!A0Z(x)) {
                    this.A0X.abortAnimation();
                    scrollTo(0, oldY);
                }
            }
            C3H.A07(this);
            return;
        }
        A0R(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || A0b(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C3N c3nA07;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int r4 = 0; r4 < childCount; r4++) {
            View childAt = getChildAt(r4);
            int childCount2 = childAt.getVisibility();
            if (childCount2 == 0 && (c3nA07 = A07(childAt)) != null) {
                int r3 = c3nA07.A02;
                String[] strArr = A0v;
                String str = strArr[7];
                String str2 = strArr[0];
                int i = str.charAt(10);
                int childCount3 = str2.charAt(10);
                if (i != childCount3) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0v;
                strArr2[4] = "";
                strArr2[5] = "";
                int childCount4 = this.A00;
                if (r3 == childCount4 && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0054  */
    /* JADX WARN: Code duplicated, block: B:21:0x0094  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d5  */
    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean zIsFinished;
        int overScrollMode;
        boolean needsInvalidate;
        super.draw(canvas);
        boolean z = false;
        int overScrollMode2 = getOverScrollMode();
        if (overScrollMode2 == 0) {
            zIsFinished = this.A0V.isFinished();
            overScrollMode = A0v[1].length();
            if (overScrollMode != 12) {
                A0v[1] = "sR19g1oBfMrUqPxbyG4ArbsnA";
                if (!zIsFinished) {
                    int r5 = canvas.save();
                    int width = (getHeight() - getPaddingTop()) - getPaddingBottom();
                    int height = getWidth();
                    canvas.rotate(270.0f);
                    int overScrollMode3 = -width;
                    canvas.translate(overScrollMode3 + getPaddingTop(), this.A02 * height);
                    this.A0V.setSize(width, height);
                    boolean needsInvalidate2 = this.A0V.draw(canvas);
                    z = false | needsInvalidate2;
                    canvas.restoreToCount(r5);
                }
            } else {
                String[] strArr = A0v;
                strArr[4] = "";
                strArr[5] = "";
                if (!zIsFinished) {
                    int r6 = canvas.save();
                    int width2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                    int height2 = getWidth();
                    canvas.rotate(270.0f);
                    int overScrollMode4 = -width2;
                    canvas.translate(overScrollMode4 + getPaddingTop(), this.A02 * height2);
                    this.A0V.setSize(width2, height2);
                    boolean needsInvalidate3 = this.A0V.draw(canvas);
                    z = false | needsInvalidate3;
                    canvas.restoreToCount(r6);
                }
            }
            needsInvalidate = this.A0W.isFinished();
            if (!needsInvalidate) {
                int width3 = canvas.save();
                int width4 = getWidth();
                int height3 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.A07 + 1.0f)) * width4);
                this.A0W.setSize(height3, width4);
                boolean needsInvalidate4 = this.A0W.draw(canvas);
                z |= needsInvalidate4;
                canvas.restoreToCount(width3);
            }
        } else {
            if (overScrollMode2 == 1) {
                AnonymousClass32 anonymousClass32 = this.A01;
                String[] strArr2 = A0v;
                String str = strArr2[7];
                String str2 = strArr2[0];
                int overScrollMode5 = str.charAt(10);
                if (overScrollMode5 != str2.charAt(10)) {
                    throw new RuntimeException();
                }
                A0v[1] = "uCo1AgFx4bPu4bwpitwpleYcuNfeFds";
                if (anonymousClass32 != null && anonymousClass32.A05() > 1) {
                    zIsFinished = this.A0V.isFinished();
                    overScrollMode = A0v[1].length();
                    if (overScrollMode != 12) {
                        A0v[1] = "sR19g1oBfMrUqPxbyG4ArbsnA";
                        if (!zIsFinished) {
                            int r7 = canvas.save();
                            int width5 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                            int height4 = getWidth();
                            canvas.rotate(270.0f);
                            int overScrollMode6 = -width5;
                            canvas.translate(overScrollMode6 + getPaddingTop(), this.A02 * height4);
                            this.A0V.setSize(width5, height4);
                            boolean needsInvalidate5 = this.A0V.draw(canvas);
                            z = false | needsInvalidate5;
                            canvas.restoreToCount(r7);
                        }
                    } else {
                        String[] strArr3 = A0v;
                        strArr3[4] = "";
                        strArr3[5] = "";
                        if (!zIsFinished) {
                            int r8 = canvas.save();
                            int width6 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                            int height5 = getWidth();
                            canvas.rotate(270.0f);
                            int overScrollMode7 = -width6;
                            canvas.translate(overScrollMode7 + getPaddingTop(), this.A02 * height5);
                            this.A0V.setSize(width6, height5);
                            boolean needsInvalidate6 = this.A0V.draw(canvas);
                            z = false | needsInvalidate6;
                            canvas.restoreToCount(r8);
                        }
                    }
                    needsInvalidate = this.A0W.isFinished();
                    if (!needsInvalidate) {
                        int width7 = canvas.save();
                        int width8 = getWidth();
                        int height6 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                        canvas.rotate(90.0f);
                        canvas.translate(-getPaddingTop(), (-(this.A07 + 1.0f)) * width8);
                        this.A0W.setSize(height6, width8);
                        boolean needsInvalidate7 = this.A0W.draw(canvas);
                        z |= needsInvalidate7;
                        canvas.restoreToCount(width7);
                    }
                }
            }
            this.A0V.finish();
            this.A0W.finish();
        }
        if (z) {
            C3H.A07(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.A0S;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C3O();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C3O(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public AnonymousClass32 getAdapter() {
        return this.A01;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int r3, int r4) {
        int result = this.A0F == 2 ? (r3 - 1) - r4 : r4;
        int index = ((C3O) this.A0d.get(result).getLayoutParams()).A01;
        return index;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public int getCurrentItem() {
        return this.A00;
    }

    public int getOffscreenPageLimit() {
        return this.A0L;
    }

    public int getPageMargin() {
        return this.A0M;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A0i = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.A0s);
        Scroller scroller = this.A0X;
        if (scroller != null && !scroller.isFinished()) {
            this.A0X.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.A0M > 0 && this.A0S != null && this.A0t.size() > 0 && this.A01 != null) {
            int pos = getScrollX();
            int lastPos = getWidth();
            float f2 = this.A0M / lastPos;
            int itemCount = 0;
            C3N c3n = this.A0t.get(0);
            float marginOffset = c3n.A00;
            int size = this.A0t.size();
            int r0 = this.A0t.get(size - 1).A02;
            for (int r5 = c3n.A02; r5 < r0; r5++) {
                while (r5 > c3n.A02 && itemCount < size) {
                    itemCount++;
                    C3N c3n2 = this.A0t.get(itemCount);
                    String[] strArr = A0v;
                    String str = strArr[7];
                    String str2 = strArr[0];
                    int scrollX = str.charAt(10);
                    if (scrollX != str2.charAt(10)) {
                        throw new RuntimeException();
                    }
                    A0v[2] = "Qpfq";
                    c3n = c3n2;
                }
                if (r5 == c3n.A02) {
                    f = (c3n.A00 + c3n.A01) * lastPos;
                    float marginOffset2 = c3n.A00;
                    marginOffset = marginOffset2 + c3n.A01 + f2;
                } else {
                    float fA04 = this.A01.A04(r5);
                    f = (marginOffset + fA04) * lastPos;
                    marginOffset += fA04 + f2;
                }
                if (this.A0M + f > pos) {
                    Drawable drawable = this.A0S;
                    int r14 = Math.round(f);
                    int r13 = this.A0Q;
                    int width = Math.round(this.A0M + f);
                    drawable.setBounds(r14, r13, width, this.A09);
                    Drawable drawable2 = this.A0S;
                    String[] strArr2 = A0v;
                    String str3 = strArr2[7];
                    String str4 = strArr2[0];
                    int width2 = str3.charAt(10);
                    if (width2 != str4.charAt(10)) {
                        A0v[1] = "";
                        drawable2.draw(canvas);
                    } else {
                        String[] strArr3 = A0v;
                        strArr3[4] = "";
                        strArr3[5] = "";
                        drawable2.draw(canvas);
                    }
                }
                int r15 = pos + lastPos;
                int width3 = A0v[1].length();
                if (width3 == 12) {
                    throw new RuntimeException();
                }
                A0v[1] = "DrXdt";
                if (f > r15) {
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f;
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            A0U();
            String[] strArr = A0v;
            if (strArr[4].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            A0v[2] = "iW5W";
            return false;
        }
        if (action != 0) {
            if (this.A0k) {
                return true;
            }
            if (this.A0m) {
                return false;
            }
        }
        switch (action) {
            case 0:
                float x = motionEvent.getX();
                this.A03 = x;
                this.A05 = x;
                float y = motionEvent.getY();
                this.A04 = y;
                this.A06 = y;
                this.A08 = motionEvent.getPointerId(0);
                this.A0m = false;
                this.A0l = true;
                this.A0X.computeScrollOffset();
                if (this.A0P != 2 || Math.abs(this.A0X.getFinalX() - this.A0X.getCurrX()) <= this.A0C) {
                    A0R(false);
                    this.A0k = false;
                } else {
                    this.A0X.abortAnimation();
                    this.A0o = false;
                    A0f();
                    this.A0k = true;
                    A0T(true);
                    setScrollState(1);
                }
                break;
            case 2:
                int r1 = this.A08;
                if (r1 != -1) {
                    int r2 = motionEvent.findPointerIndex(r1);
                    float x2 = motionEvent.getX(r2);
                    float f2 = x2 - this.A05;
                    float fAbs = Math.abs(f2);
                    float y2 = motionEvent.getY(r2);
                    float y3 = Math.abs(y2 - this.A04);
                    if (f2 != 0.0f && !A0Y(this.A05, f2) && A0d(this, false, (int) f2, (int) x2, (int) y2)) {
                        this.A05 = x2;
                        this.A06 = y2;
                        this.A0m = true;
                        return false;
                    }
                    int r3 = this.A0R;
                    if (fAbs > r3 && 0.5f * fAbs > y3) {
                        this.A0k = true;
                        A0T(true);
                        setScrollState(1);
                        if (f2 <= 0.0f) {
                            f = this.A03 - this.A0R;
                        } else {
                            float f3 = this.A03;
                            int r9 = this.A0R;
                            String[] strArr2 = A0v;
                            if (strArr2[7].charAt(10) != strArr2[0].charAt(10)) {
                                f = f3 + r9;
                            } else {
                                String[] strArr3 = A0v;
                                strArr3[7] = "WpQimEPBWZ8vG05HKhTxshBMY3NNEur0";
                                strArr3[0] = "BEtp4ufX6D8x3OZlDxdpMoFh1oKQqP0t";
                                f = f3 + r9;
                            }
                        }
                        this.A05 = f;
                        this.A06 = y2;
                        setScrollingCacheEnabled(true);
                    } else if (y3 > r3) {
                        this.A0m = true;
                    }
                    if (this.A0k && A0X(x2)) {
                        C3H.A07(this);
                    }
                }
                break;
            case 6:
                A0P(motionEvent);
                break;
        }
        VelocityTracker velocityTracker = this.A0U;
        if (A0v[2].length() == 14) {
            throw new RuntimeException();
        }
        String[] strArr4 = A0v;
        strArr4[3] = "qZEBvpK5WM51NnTYZj9Wv9V85vPNkfCF";
        strArr4[6] = "8DoAZte0LwUXg2aXlHvSBWFBy3vUeqDy";
        if (velocityTracker == null) {
            this.A0U = VelocityTracker.obtain();
        }
        this.A0U.addMovement(motionEvent);
        return this.A0k;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int r20, int r21, int r22, int r23) {
        boolean z2;
        C3N c3nA07;
        int height;
        int count;
        int paddingBottom = getChildCount();
        int decorCount = r22 - r20;
        int scrollX = r23 - r21;
        int childTop = getPaddingLeft();
        int i = getPaddingTop();
        int childLeft = getPaddingRight();
        int paddingBottom2 = getPaddingBottom();
        int hgrav = getScrollX();
        int i2 = 0;
        int paddingRight = 0;
        while (true) {
            int width = 8;
            String[] strArr = A0v;
            String str = strArr[4];
            String str2 = strArr[5];
            int count2 = str.length();
            if (count2 == str2.length()) {
                A0v[1] = "";
                if (paddingRight < paddingBottom) {
                    View childAt = getChildAt(paddingRight);
                    if (childAt.getVisibility() != 8) {
                        C3O c3o = (C3O) childAt.getLayoutParams();
                        if (c3o.A05) {
                            int count3 = c3o.A04 & 7;
                            int childTop2 = c3o.A04 & 112;
                            switch (count3) {
                                case 1:
                                    height = Math.max((decorCount - childAt.getMeasuredWidth()) / 2, childTop);
                                    break;
                                case 2:
                                case 4:
                                default:
                                    height = childTop;
                                    break;
                                case 3:
                                    height = childTop;
                                    childTop += childAt.getMeasuredWidth();
                                    break;
                                case 5:
                                    int height2 = decorCount - childLeft;
                                    int measuredWidth = childAt.getMeasuredWidth();
                                    String[] strArr2 = A0v;
                                    String str3 = strArr2[7];
                                    String str4 = strArr2[0];
                                    int count4 = str3.charAt(10);
                                    if (count4 == str4.charAt(10)) {
                                        A0v[1] = "51Hkg";
                                        height = height2 - measuredWidth;
                                        childLeft += childAt.getMeasuredWidth();
                                    }
                                    break;
                            }
                            switch (childTop2) {
                                case 16:
                                    count = Math.max((scrollX - childAt.getMeasuredHeight()) / 2, i);
                                    break;
                                case 48:
                                    count = i;
                                    i += childAt.getMeasuredHeight();
                                    break;
                                case 80:
                                    int count5 = scrollX - paddingBottom2;
                                    count = count5 - childAt.getMeasuredHeight();
                                    paddingBottom2 += childAt.getMeasuredHeight();
                                    break;
                                default:
                                    count = i;
                                    break;
                            }
                            int height3 = height + hgrav;
                            int width2 = height3 + childAt.getMeasuredWidth();
                            childAt.layout(height3, count, width2, childAt.getMeasuredHeight() + count);
                            i2++;
                        } else {
                            continue;
                        }
                    }
                    paddingRight++;
                } else {
                    int decorCount2 = (decorCount - childTop) - childLeft;
                    int paddingRight2 = 0;
                    while (paddingRight2 < paddingBottom) {
                        View childAt2 = getChildAt(paddingRight2);
                        if (childAt2.getVisibility() != width) {
                            C3O c3o2 = (C3O) childAt2.getLayoutParams();
                            if (!c3o2.A05 && (c3nA07 = A07(childAt2)) != null) {
                                int height4 = childTop + ((int) (decorCount2 * c3nA07.A00));
                                if (c3o2.A03) {
                                    c3o2.A03 = false;
                                    int widthSpec = View.MeasureSpec.makeMeasureSpec((int) (decorCount2 * c3o2.A00), 1073741824);
                                    childAt2.measure(widthSpec, View.MeasureSpec.makeMeasureSpec((scrollX - i) - paddingBottom2, 1073741824));
                                }
                                int heightSpec = childAt2.getMeasuredWidth();
                                int widthSpec2 = childAt2.getMeasuredHeight();
                                int r0 = i;
                                childAt2.layout(height4, r0, heightSpec + height4, widthSpec2 + r0);
                            }
                        }
                        paddingRight2++;
                        width = 8;
                    }
                    this.A0Q = i;
                    this.A09 = scrollX - paddingBottom2;
                    this.A0D = i2;
                    if (this.A0i) {
                        int r5 = this.A00;
                        z2 = false;
                        String[] strArr3 = A0v;
                        if (strArr3[4].length() != strArr3[5].length()) {
                            throw new RuntimeException();
                        }
                        String[] strArr4 = A0v;
                        strArr4[4] = "";
                        strArr4[5] = "";
                        A0M(r5, false, 0, false);
                    } else {
                        z2 = false;
                    }
                    this.A0i = z2;
                    return;
                }
            }
        }
        throw new RuntimeException();
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int r8, Rect rect) {
        int end;
        int r6;
        C3N c3nA07;
        int i = getChildCount();
        int count = r8 & 2;
        if (count != 0) {
            end = 0;
            r6 = 1;
        } else {
            end = i - 1;
            r6 = -1;
            i = -1;
        }
        while (end != i) {
            View child = getChildAt(end);
            int index = A0v[2].length();
            if (index == 14) {
                throw new RuntimeException();
            }
            String[] strArr = A0v;
            strArr[3] = "wvs0VrXDMEHK1ZrgMliCmQkmYIqFRPYZ";
            strArr[6] = "yeuyy9yC0QSIfk9tyj8D1No5khczL5F7";
            int count2 = child.getVisibility();
            if (count2 == 0 && (c3nA07 = A07(child)) != null) {
                int index2 = c3nA07.A02;
                int count3 = this.A00;
                if (index2 == count3 && child.requestFocus(r8, rect)) {
                    return true;
                }
            }
            end += r6;
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof WrappedParcelable)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader == null) {
            Context context = getContext();
            String[] strArr = A0v;
            if (strArr[3].charAt(15) == strArr[6].charAt(15)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0v;
            strArr2[7] = "Ly8LvMv3iU8o2fiJAVqvd6K7Aqz3gZKY";
            strArr2[0] = "HcNmsPXina8Ul250FP3kUGj1pgK53N1r";
            classLoader = context.getClassLoader();
        }
        Parcelable state = ((WrappedParcelable) parcelable).unwrap(classLoader);
        if (!(state instanceof ViewPager$SavedState)) {
            super.onRestoreInstanceState(state);
            return;
        }
        ViewPager$SavedState viewPager$SavedState = (ViewPager$SavedState) state;
        super.onRestoreInstanceState(viewPager$SavedState.A02());
        if (this.A01 != null) {
            A0N(viewPager$SavedState.A00, false, true);
            return;
        }
        this.A0O = viewPager$SavedState.A00;
        this.A0T = viewPager$SavedState.A01;
        this.A0c = viewPager$SavedState.A02;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable superState = super.onSaveInstanceState();
        ViewPager$SavedState ss = new ViewPager$SavedState(superState);
        ss.A00 = this.A00;
        AnonymousClass32 anonymousClass32 = this.A01;
        if (anonymousClass32 != null) {
            Parcelable superState2 = anonymousClass32.A07();
            ss.A01 = superState2;
        }
        return new WrappedParcelable(ss);
    }

    @Override // android.view.View
    public final void onSizeChanged(int r2, int r3, int r4, int r5) {
        super.onSizeChanged(r2, r3, r4, r5);
        if (r2 != r4) {
            int r0 = this.A0M;
            A0K(r2, r4, r0, r0);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.A0j) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [com.facebook.ads.redexgen.X.3S] */
    public void setAdapter(AnonymousClass32 anonymousClass32) {
        AnonymousClass32 anonymousClass33 = this.A01;
        if (anonymousClass33 != null) {
            anonymousClass33.A0A(null);
            for (int r5 = 0; r5 < i; r5++) {
                C3N c3n = this.A0t.get(r5);
                this.A01.A0B(this, c3n.A02, c3n.A03);
            }
            this.A0t.clear();
            A0A();
            this.A00 = 0;
            scrollTo(0, 0);
        }
        this.A01 = anonymousClass32;
        this.A0G = 0;
        if (anonymousClass32 != null) {
            if (this.A0b == null) {
                this.A0b = new DataSetObserver() { // from class: com.facebook.ads.redexgen.X.3S
                    @Override // android.database.DataSetObserver
                    public final void onChanged() {
                        this.A00.A0e();
                    }

                    @Override // android.database.DataSetObserver
                    public final void onInvalidated() {
                        this.A00.A0e();
                    }
                };
            }
            this.A01.A0A(this.A0b);
            this.A0o = false;
            boolean z = this.A0i;
            this.A0i = true;
            AnonymousClass32 oldAdapter = this.A01;
            this.A0G = oldAdapter.A05();
            if (this.A0O >= 0) {
                A0N(this.A0O, false, true);
                this.A0O = -1;
                this.A0T = null;
                this.A0c = null;
            } else if (!z) {
                A0f();
            } else {
                requestLayout();
            }
        }
        List<ViewPager.OnAdapterChangeListener> list = this.A0e;
        if (list != null && !list.isEmpty() && 0 < this.A0e.size()) {
            this.A0e.get(0);
            throw new NullPointerException(A08(381, 16, 117));
        }
    }

    public void setCurrentItem(int r3) {
        this.A0o = false;
        A0N(r3, !this.A0i, false);
    }

    public void setOffscreenPageLimit(int r6) {
        if (r6 < 1) {
            Log.w(A08(300, 9, 47), A08(127, 31, 60) + r6 + A08(51, 26, 90) + 1);
            r6 = 1;
        }
        if (r6 != this.A0L) {
            this.A0L = r6;
            A0f();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(C3Q c3q) {
        this.A0Z = c3q;
    }

    public void setPageMargin(int r3) {
        int width = this.A0M;
        this.A0M = r3;
        int oldMargin = getWidth();
        A0K(oldMargin, oldMargin, r3, width);
        requestLayout();
    }

    public void setPageMarginDrawable(int r2) {
        setPageMarginDrawable(C2Y.A00(getContext(), r2));
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.A0S = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int r2) {
        if (this.A0P == r2) {
            return;
        }
        this.A0P = r2;
        if (this.A0a != null) {
            A0S(r2 != 0);
        }
        A0F(r2);
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.A0p != z) {
            this.A0p = z;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.A0S;
    }
}
