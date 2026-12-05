package in.swiggy.android.menupage.menuprogressbar;

import android.content.SharedPreferences;
import android.view.ViewGroup;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56326a;
    public final /* synthetic */ CircularProgressIndicator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DlsTextView f56327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DlsTextView f56328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaterialCardView f56329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f56330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MenuFragmentV4 f56331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f56332h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mvvm.services.k f56333i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.analytics.interfaces.a f56334j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f56335k;

    public /* synthetic */ b(CircularProgressIndicator circularProgressIndicator, DlsTextView dlsTextView, DlsTextView dlsTextView2, MaterialCardView materialCardView, float f2, MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, int i2) {
        this.f56326a = i2;
        this.b = circularProgressIndicator;
        this.f56327c = dlsTextView;
        this.f56328d = dlsTextView2;
        this.f56329e = materialCardView;
        this.f56330f = f2;
        this.f56331g = menuFragmentV4;
        this.f56332h = str;
        this.f56333i = kVar;
        this.f56334j = aVar;
        this.f56335k = sharedPreferences;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2 = this.f56326a;
        float f2 = this.f56330f;
        MaterialCardView materialCardView = this.f56329e;
        DlsTextView dlsTextView = this.f56328d;
        DlsTextView dlsTextView2 = this.f56327c;
        CircularProgressIndicator circularProgressIndicator = this.b;
        switch (i2) {
            case 0:
                circularProgressIndicator.setVisibility(8);
                dlsTextView2.setVisibility(8);
                dlsTextView.setVisibility(8);
                ViewGroup.LayoutParams layoutParams = materialCardView.getLayoutParams();
                marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = (int) f2;
                }
                u.f56471a.o(this.f56331g, this.f56332h, this.f56333i, this.f56334j, this.f56335k);
                break;
            default:
                circularProgressIndicator.setVisibility(8);
                dlsTextView2.setVisibility(8);
                dlsTextView.setVisibility(8);
                ViewGroup.LayoutParams layoutParams2 = materialCardView.getLayoutParams();
                marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = (int) f2;
                }
                u.f56471a.o(this.f56331g, this.f56332h, this.f56333i, this.f56334j, this.f56335k);
                break;
        }
        return Unit.f87273a;
    }
}
