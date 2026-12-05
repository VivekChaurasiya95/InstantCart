package in.swiggy.android.menupage.menuprogressbar;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.feature.menuprogressbar.model.InlineImage;
import in.swiggy.android.tejas.feature.menuprogressbar.model.InlineImagePosition;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends com.bumptech.glide.request.target.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f56382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DlsTextView f56383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f56384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InlineImage f56385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f56386h;

    public i(int i2, DlsTextView dlsTextView, String str, InlineImage inlineImage, boolean z) {
        this.f56382d = i2;
        this.f56383e = dlsTextView;
        this.f56384f = str;
        this.f56385g = inlineImage;
        this.f56386h = z;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void f(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.i
    public final void g(Object obj, com.bumptech.glide.request.transition.d dVar) {
        SpannableStringBuilder spannableStringBuilderA;
        Drawable drawable = (Drawable) obj;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        Integer numValueOf = Integer.valueOf(intrinsicWidth);
        if (intrinsicWidth <= 0) {
            numValueOf = null;
        }
        int i2 = this.f56382d;
        int iIntValue = numValueOf != null ? numValueOf.intValue() : i2;
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Integer numValueOf2 = Integer.valueOf(intrinsicHeight);
        if (intrinsicHeight <= 0) {
            numValueOf2 = null;
        }
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : i2;
        int iMin = Math.min(iIntValue2, i2);
        drawable.setBounds(0, 0, (iIntValue * iMin) / iIntValue2, iMin);
        in.swiggy.android.commonsui.ui.view.f fVar = new in.swiggy.android.commonsui.ui.view.f(drawable, Build.VERSION.SDK_INT >= 29 ? 2 : 1);
        InlineImagePosition position = this.f56385g.getPosition();
        DlsTextView dlsTextView = this.f56383e;
        String str = this.f56384f;
        if (this.f56386h) {
            Spanned spannedFromHtml = Html.fromHtml(str);
            if ((position != null ? g.f56378a[position.ordinal()] : -1) == 1) {
                spannableStringBuilderA = new SpannableStringBuilder();
                spannableStringBuilderA.append((CharSequence) " ");
                spannableStringBuilderA.setSpan(fVar, 0, 1, 33);
                spannableStringBuilderA.append((CharSequence) " ");
                spannableStringBuilderA.append((CharSequence) spannedFromHtml);
            } else {
                spannableStringBuilderA = new SpannableStringBuilder(spannedFromHtml);
                spannableStringBuilderA.append((CharSequence) " ");
                int length = spannableStringBuilderA.length();
                spannableStringBuilderA.append((CharSequence) " ");
                spannableStringBuilderA.setSpan(fVar, length, spannableStringBuilderA.length(), 33);
            }
        } else {
            in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
            if ((position != null ? g.f56378a[position.ordinal()] : -1) == 1) {
                eVar.d(fVar, null, 33);
                eVar.i(" ");
                eVar.i(str);
                Context context = dlsTextView.getContext();
                context.getClass();
                spannableStringBuilderA = eVar.a(context);
            } else {
                eVar.i(str);
                eVar.i(" ");
                eVar.d(fVar, null, 33);
                Context context2 = dlsTextView.getContext();
                context2.getClass();
                spannableStringBuilderA = eVar.a(context2);
            }
        }
        dlsTextView.setText(spannableStringBuilderA);
    }
}
