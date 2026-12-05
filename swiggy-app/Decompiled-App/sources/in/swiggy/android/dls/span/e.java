package in.swiggy.android.dls.span;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import androidx.compose.material.g;
import in.swiggy.android.compose.search.result.l0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45195a;
    public final SpannableStringBuilder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f45196c;

    public e(String str) {
        str.getClass();
        this.b = new SpannableStringBuilder(str);
        this.f45196c = new ArrayList();
    }

    public final SpannableStringBuilder a(Context context) {
        context.getClass();
        ArrayList arrayList = this.f45196c;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(context);
        }
        arrayList.clear();
        return this.b;
    }

    public final void b(TextColor textColor) {
        textColor.getClass();
        this.f45196c.add(new c(this, textColor, 1));
    }

    public final void c(TextColor textColor, ThemeType themeType) {
        textColor.getClass();
        this.f45196c.add(new in.swiggy.android.dls.compose.filterchip.dropdown.a(1, this, textColor, themeType));
    }

    public final void d(ImageSpan imageSpan, TextColor textColor, int i2) {
        imageSpan.getClass();
        this.f45196c.add(new g(this, imageSpan, textColor, i2, 3));
    }

    public final void e(Context context, TextColor textColor, ThemeType themeType) {
        Resources.Theme theme;
        context.getClass();
        textColor.getClass();
        if (themeType == null || (theme = u.k0(themeType, context)) == null) {
            theme = context.getTheme();
        }
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(new int[]{textColor.getColorAttr()});
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        DlsTextColorSpan dlsTextColorSpan = new DlsTextColorSpan(color);
        int i2 = this.f45195a;
        SpannableStringBuilder spannableStringBuilder = this.b;
        spannableStringBuilder.setSpan(dlsTextColorSpan, i2, spannableStringBuilder.length(), 18);
    }

    public final void f() {
        this.f45196c.add(new b(this, 1));
    }

    public final void g(TextStyle textStyle) {
        textStyle.getClass();
        this.f45196c.add(new d(1, this, textStyle));
    }

    public final void h(TextStyleV2 textStyleV2) {
        textStyleV2.getClass();
        this.f45196c.add(new l0(29, this, textStyleV2));
    }

    public final void i(String str) {
        str.getClass();
        this.f45196c.add(new d(0, this, str));
    }

    public final void j() {
        this.f45196c.add(new b(this, 0));
    }

    public /* synthetic */ e() {
        this("");
    }
}
