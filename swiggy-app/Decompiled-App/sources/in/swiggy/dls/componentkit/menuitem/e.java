package in.swiggy.dls.componentkit.menuitem;

import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.text.StringsKt;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements in.swiggy.android.dls.imageloading.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81050a;

    public /* synthetic */ e(int i2) {
        this.f81050a = i2;
    }

    public static void i(DlsTextView dlsTextView, String str, DietaryClassification dietaryClassification, TextStyleV2 textStyleV2, j0 j0Var) {
        str.getClass();
        dietaryClassification.getClass();
        textStyleV2.getClass();
        j0Var.getClass();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int smallIcon = dietaryClassification.getSmallIcon();
        int dimensionPixelSize = dlsTextView.getResources().getDimensionPixelSize(j0Var.f81087a);
        dlsTextView.setTextStyleV2(textStyleV2);
        Drawable drawable = dlsTextView.getContext().getDrawable(smallIcon);
        if (drawable != null) {
            drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            in.swiggy.android.dls.textview.a aVar = new in.swiggy.android.dls.textview.a(drawable, 0.1f, true);
            spannableStringBuilder.append((CharSequence) CLConstants.DOT_SALT_DELIMETER);
            spannableStringBuilder.setSpan(aVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        if (str.length() > 10 && !StringsKt.K(str.substring(0, 10), " ", false)) {
            str = defpackage.w.m(str.substring(0, 10), " ", str.substring(10));
        }
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) str);
        dlsTextView.setText(spannableStringBuilder);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        int i2 = this.f81050a;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        int i2 = this.f81050a;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }
}
