package com.facebook.ads.redexgen.X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.text.Layout;
import android.transition.AutoTransition;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class LV {
    public static byte[] A00;
    public static final int A01;
    public static final int A02;
    public static final ConcurrentHashMap<Integer, Integer> A03;
    public static final AtomicInteger A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static int A03(TextView textView) {
        Layout layout;
        int lineCount;
        if (textView == null || textView.getLayout() == null || (lineCount = (layout = textView.getLayout()).getLineCount()) <= 0) {
            return 0;
        }
        double ellipsisCount = layout.getEllipsisCount(lineCount - 1);
        return (int) Math.ceil(ellipsisCount / (((double) textView.getText().length()) - ellipsisCount));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Drawable A09(int r2, int r3, int r4, int r5) {
        return Build.VERSION.SDK_INT >= 21 ? new RippleDrawable(ColorStateList.valueOf(r3), A06(r2, r5), A07(r4, r5)) : A0A(r2, r3, r5);
    }

    public static String A0D(int r2, int r3, int r4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, r2, r2 + r3);
        for (int r1 = 0; r1 < bArrCopyOfRange.length; r1++) {
            bArrCopyOfRange[r1] = (byte) ((bArrCopyOfRange[r1] - r4) - 87);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0E() {
        A00 = new byte[]{-8, -26, -13, -8, -78, -8, -22, -9, -18, -21, -78, -14, -22, -23, -18, -6, -14};
    }

    static {
        A0E();
        A02 = C00522d.A01(-1, 0);
        A01 = C00522d.A01(-16777216, 115);
        A04 = new AtomicInteger(1);
        A03 = new ConcurrentHashMap<>();
    }

    public static int A00() {
        AtomicInteger atomicInteger;
        int newValue;
        int result;
        do {
            atomicInteger = A04;
            newValue = atomicInteger.get();
            result = newValue + 1;
            if (result > 16777215) {
                result = 1;
            }
        } while (!atomicInteger.compareAndSet(newValue, result));
        return newValue;
    }

    public static int A01(int r2) {
        return (int) TypedValue.applyDimension(2, r2, C0477Ku.A03);
    }

    public static int A02(int r2) {
        if (A0a(r2)) {
            return C00522d.A02(r2, -1, 0.4f);
        }
        return C00522d.A02(r2, -16777216, 0.2f);
    }

    public static int A04(TextView textView, int r4) {
        int lineHeightTitle = A03(textView);
        int lines = 0;
        int extraLinesRequired = textView.getLineHeight();
        while (r4 > extraLinesRequired && lines < lineHeightTitle) {
            lines++;
            r4 -= extraLinesRequired;
        }
        return lines;
    }

    public static Drawable A05(int r1, int r2) {
        return A08(r1, A02(r1), r2);
    }

    public static Drawable A06(int r2, int r3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(r2);
        gradientDrawable.setCornerRadius(r3);
        return gradientDrawable;
    }

    public static Drawable A07(int r3, int r4) {
        float[] fArr = new float[8];
        Arrays.fill(fArr, r4);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.getPaint().setColor(r3);
        return shapeDrawable;
    }

    public static Drawable A08(int r0, int r1, int r2) {
        return A09(r0, r1, r0, r2);
    }

    public static StateListDrawable A0A(int r3, int r4, int r5) {
        return A0B(new int[][]{new int[]{R.attr.state_pressed}, new int[0]}, new int[]{r4, r3}, r5);
    }

    public static StateListDrawable A0B(int[][] r4, int[] r5, int r6) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        for (int r2 = 0; r2 < r4.length; r2++) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(r5[r2]);
            gradientDrawable.setCornerRadius(r6);
            stateListDrawable.addState(r4[r2], gradientDrawable);
        }
        return stateListDrawable;
    }

    public static TextView A0C(ViewGroup viewGroup) {
        for (int r2 = 0; r2 < i; r2++) {
            View v = viewGroup.getChildAt(r2);
            if (v instanceof TextView) {
                return (TextView) v;
            }
            if (v instanceof ViewGroup) {
                A0C((ViewGroup) v);
            }
        }
        return null;
    }

    public static void A0F(int r13, View view) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.8f, 1.0f, 0.8f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(r13 / 3);
        scaleAnimation.setInterpolator(new AccelerateInterpolator());
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation2.setDuration((r13 / 3) * 2);
        scaleAnimation2.setInterpolator(new BounceInterpolator());
        scaleAnimation.setAnimationListener(new C0701Tt(view, scaleAnimation2));
        view.startAnimation(scaleAnimation);
    }

    public static void A0G(int r2, View view) {
        Integer viewId = A03.get(Integer.valueOf(r2));
        if (viewId != null) {
            view.setId(viewId.intValue());
        } else {
            A0K(view);
        }
    }

    public static void A0H(View view) {
        A0N(view, 8);
    }

    public static void A0I(View view) {
        ViewParent parent = view.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            A0T((ViewGroup) parent);
        }
    }

    public static void A0J(View view) {
        ViewGroup parent;
        if (view != null && (parent = (ViewGroup) view.getParent()) != null) {
            parent.removeView(view);
        }
    }

    public static void A0K(View view) {
        if (view == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            view.setId(View.generateViewId());
        } else {
            view.setId(A00());
        }
    }

    public static void A0L(View view) {
        A0N(view, 0);
    }

    public static void A0M(View view, int r3) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(new ColorDrawable(r3));
        } else {
            view.setBackgroundDrawable(new ColorDrawable(r3));
        }
    }

    public static void A0N(View view, int r1) {
        if (view != null) {
            view.setVisibility(r1);
        }
    }

    public static void A0O(View view, int r2, int r3) {
        A0S(view, A08(r2, A02(r2), r3));
    }

    public static void A0P(View view, int r4, int r5, int r6) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{A02, A01});
        gradientDrawable.setCornerRadius(r4);
        gradientDrawable.setStroke(r5, r6);
        A0S(view, gradientDrawable);
    }

    public static void A0Q(View view, int r2, int r3, int r4) {
        A0S(view, A09(r2, A02(r2), r3, r4));
    }

    public static void A0R(View view, Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{A02, A01});
        gradientDrawable.setCornerRadius(0.0f);
        A0S(view, gradientDrawable);
    }

    public static void A0S(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    public static void A0T(ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT > 19) {
            A0U(viewGroup, 200);
        }
    }

    public static void A0U(ViewGroup viewGroup, int r3) {
        if (Build.VERSION.SDK_INT > 19) {
            A0W(viewGroup, new AutoTransition(), r3);
        }
    }

    public static void A0V(ViewGroup viewGroup, Transition transition) {
        if (Build.VERSION.SDK_INT > 19) {
            A0W(viewGroup, transition, 200);
        }
    }

    public static void A0W(ViewGroup viewGroup, Transition transition, int r4) {
        transition.setDuration(r4);
        transition.setInterpolator(new AccelerateDecelerateInterpolator());
        TransitionManager.beginDelayedTransition(viewGroup, transition);
    }

    public static void A0X(TextView textView, boolean z, int r6) {
        Typeface typeface;
        if (z) {
            typeface = Build.VERSION.SDK_INT >= 21 ? Typeface.create(A0D(0, 17, 46), 0) : Typeface.create(Typeface.SANS_SERIF, 1);
        } else {
            Typeface typeface2 = Typeface.SANS_SERIF;
            typeface = Typeface.create(typeface2, 0);
        }
        textView.setTypeface(typeface);
        textView.setTextSize(2, r6);
    }

    public static void A0Y(Toast toast, String str, int r3, int r4, int r5) {
        if (toast == null) {
            return;
        }
        toast.setGravity(r3, r4, r5);
        TextView textViewA0C = A0C((ViewGroup) toast.getView());
        if (textViewA0C != null) {
            textViewA0C.setText(str);
            textViewA0C.setGravity(17);
        }
    }

    public static void A0Z(View... viewArr) {
        for (View view : viewArr) {
            A0J(view);
        }
    }

    public static boolean A0a(int r4) {
        return C00522d.A00(r4) < 0.5d;
    }
}
