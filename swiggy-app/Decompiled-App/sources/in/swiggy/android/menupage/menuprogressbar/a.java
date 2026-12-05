package in.swiggy.android.menupage.menuprogressbar;

import android.content.SharedPreferences;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MenuFragmentV4 f56320a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.analytics.interfaces.a f56321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f56322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mvvm.services.k f56323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ NudgeOfferDetails f56324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f56325g;

    public /* synthetic */ a(MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, in.swiggy.android.mvvm.services.k kVar, NudgeOfferDetails nudgeOfferDetails, long j2) {
        this.f56320a = menuFragmentV4;
        this.b = str;
        this.f56321c = aVar;
        this.f56322d = sharedPreferences;
        this.f56323e = kVar;
        this.f56324f = nudgeOfferDetails;
        this.f56325g = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        u.f56471a.e(this.f56320a, this.b, this.f56321c, this.f56322d, this.f56323e, this.f56324f, this.f56325g);
        return Unit.f87273a;
    }
}
