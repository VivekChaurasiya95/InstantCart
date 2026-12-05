package in.swiggy.android.discovery.shimmercomms;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.style.ImageSpan;
import androidx.collection.g;
import com.airbnb.lottie.LottieAnimationView;
import in.swiggy.android.dls.span.e;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends com.bumptech.glide.request.target.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f42448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f42449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f42450f;

    public c(in.swiggy.android.nux.onboarding.models.a aVar, LottieAnimationView lottieAnimationView, String str) {
        this.f42448d = 2;
        this.f42449e = lottieAnimationView;
        this.f42450f = str;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void f(Drawable drawable) {
        switch (this.f42448d) {
            case 0:
                ((g) this.f42449e).put((String) this.f42450f, Boolean.FALSE);
                break;
        }
    }

    @Override // com.bumptech.glide.request.target.i
    public final void g(Object obj, com.bumptech.glide.request.transition.d dVar) {
        int i2 = this.f42448d;
        Object obj2 = this.f42450f;
        Object obj3 = this.f42449e;
        switch (i2) {
            case 0:
                ((g) obj3).put((String) obj2, Boolean.TRUE);
                break;
            case 1:
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(0, 0, 26, 26);
                e eVar = (e) obj3;
                eVar.i(" ");
                DlsTextView dlsTextView = (DlsTextView) obj2;
                com.payu.otpparser.d.O(eVar, new ImageSpan(drawable, Build.VERSION.SDK_INT >= 29 ? 2 : 1), null, 6);
                Context context = dlsTextView.getContext();
                context.getClass();
                dlsTextView.setText(eVar.a(context));
                break;
            default:
                ((LottieAnimationView) obj3).p((Bitmap) obj, (String) obj2);
                break;
        }
    }

    @Override // com.bumptech.glide.request.target.b, com.bumptech.glide.request.target.i
    public void j(Drawable drawable) {
        int i2 = this.f42448d;
        Object obj = this.f42450f;
        Object obj2 = this.f42449e;
        switch (i2) {
            case 0:
                ((g) obj2).put((String) obj, Boolean.FALSE);
                break;
            case 2:
                ((LottieAnimationView) obj2).p(null, (String) obj);
                break;
        }
    }

    public /* synthetic */ c(int i2, Object obj, Object obj2) {
        this.f42448d = i2;
        this.f42449e = obj;
        this.f42450f = obj2;
    }

    private final void i(Drawable drawable) {
    }

    private final void k(Drawable drawable) {
    }
}
