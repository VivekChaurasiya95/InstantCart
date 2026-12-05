package in.swiggy.android.referral.faq;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.composer.feature.referral.data.m;
import in.swiggy.android.composer.feature.referral.data.w;
import in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b;
import in.swiggy.android.referral.y;
import java.util.ArrayList;
import kotlin.collections.b0;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ k[] f62601h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f62602d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f62603e = new e(28);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData f62604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f62605g;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(a.class, "referralFaqModel", "getReferralFaqModel()Lin/swiggy/android/referral/faq/ReferralFaqModel;", 0);
        q.f87457a.getClass();
        f62601h = new k[]{mutablePropertyReference1Impl};
    }

    public a() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f62604f = mutableLiveData;
        this.f62605g = mutableLiveData;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        ReferralFaqModel referralFaqModel = (ReferralFaqModel) this.f62603e.getValue(this, f62601h[0]);
        if (referralFaqModel != null) {
            String str = referralFaqModel.f62599a;
            ArrayList<FaqModel> arrayList = referralFaqModel.f62600c;
            ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
            for (FaqModel faqModel : arrayList) {
                arrayList2.add(new m(faqModel.f62598a, faqModel.b, new y(1, this, faqModel, referralFaqModel)));
            }
            this.f62604f.setValue(new w(str, arrayList2, new in.swiggy.android.payment.utility.placeorder.e(5, this, referralFaqModel)));
        }
    }
}
