package in.swiggy.android.deeplinks.coordinator;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.compose.d;
import androidx.activity.result.b;
import androidx.activity.result.contract.k;
import dagger.android.support.DaggerAppCompatActivity;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.activities.SearchLocationActivityV3;
import in.swiggy.android.addresskit.models.SearchLocationV3MetaData;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.Optional;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/deeplinks/coordinator/SeoDeeplinkCoordinatorActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/e", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SeoDeeplinkCoordinatorActivity extends DaggerAppCompatActivity {
    public static final /* synthetic */ int t = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Optional f41435k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f41436l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f41437m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final b s = registerForActivityResult(new k(2), new d(this, 2));

    static {
        new e(4);
    }

    public SeoDeeplinkCoordinatorActivity() {
        final int i2 = 0;
        this.f41436l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.deeplinks.coordinator.a
            public final /* synthetic */ SeoDeeplinkCoordinatorActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                SeoDeeplinkCoordinatorActivity seoDeeplinkCoordinatorActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_type");
                    case 1:
                        int i5 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_city");
                    case 2:
                        int i6 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_search_query");
                    case 3:
                        int i7 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_menu_restaurant_id");
                    case 4:
                        int i8 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_menu_slug");
                    case 5:
                        int i9 = SeoDeeplinkCoordinatorActivity.t;
                        return (Intent) seoDeeplinkCoordinatorActivity.getIntent().getParcelableExtra("seo_menu_destination");
                    default:
                        int i10 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("original_deeplink");
                }
            }
        });
        final int i3 = 1;
        this.f41437m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.deeplinks.coordinator.a
            public final /* synthetic */ SeoDeeplinkCoordinatorActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                SeoDeeplinkCoordinatorActivity seoDeeplinkCoordinatorActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_type");
                    case 1:
                        int i6 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_city");
                    case 2:
                        int i7 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_search_query");
                    case 3:
                        int i8 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_menu_restaurant_id");
                    case 4:
                        int i9 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_menu_slug");
                    case 5:
                        int i10 = SeoDeeplinkCoordinatorActivity.t;
                        return (Intent) seoDeeplinkCoordinatorActivity.getIntent().getParcelableExtra("seo_menu_destination");
                    default:
                        int i11 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("original_deeplink");
                }
            }
        });
        final int i4 = 2;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.deeplinks.coordinator.a
            public final /* synthetic */ SeoDeeplinkCoordinatorActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                SeoDeeplinkCoordinatorActivity seoDeeplinkCoordinatorActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_type");
                    case 1:
                        int i7 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_city");
                    case 2:
                        int i8 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_search_query");
                    case 3:
                        int i9 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_menu_restaurant_id");
                    case 4:
                        int i10 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_menu_slug");
                    case 5:
                        int i11 = SeoDeeplinkCoordinatorActivity.t;
                        return (Intent) seoDeeplinkCoordinatorActivity.getIntent().getParcelableExtra("seo_menu_destination");
                    default:
                        int i12 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("original_deeplink");
                }
            }
        });
        final int i5 = 3;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.deeplinks.coordinator.a
            public final /* synthetic */ SeoDeeplinkCoordinatorActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                SeoDeeplinkCoordinatorActivity seoDeeplinkCoordinatorActivity = this.b;
                switch (i6) {
                    case 0:
                        int i7 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_type");
                    case 1:
                        int i8 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_city");
                    case 2:
                        int i9 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_search_query");
                    case 3:
                        int i10 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_menu_restaurant_id");
                    case 4:
                        int i11 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_menu_slug");
                    case 5:
                        int i12 = SeoDeeplinkCoordinatorActivity.t;
                        return (Intent) seoDeeplinkCoordinatorActivity.getIntent().getParcelableExtra("seo_menu_destination");
                    default:
                        int i13 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("original_deeplink");
                }
            }
        });
        final int i6 = 4;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.deeplinks.coordinator.a
            public final /* synthetic */ SeoDeeplinkCoordinatorActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                SeoDeeplinkCoordinatorActivity seoDeeplinkCoordinatorActivity = this.b;
                switch (i7) {
                    case 0:
                        int i8 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_type");
                    case 1:
                        int i9 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_city");
                    case 2:
                        int i10 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_search_query");
                    case 3:
                        int i11 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_menu_restaurant_id");
                    case 4:
                        int i12 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_menu_slug");
                    case 5:
                        int i13 = SeoDeeplinkCoordinatorActivity.t;
                        return (Intent) seoDeeplinkCoordinatorActivity.getIntent().getParcelableExtra("seo_menu_destination");
                    default:
                        int i14 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("original_deeplink");
                }
            }
        });
        final int i7 = 5;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.deeplinks.coordinator.a
            public final /* synthetic */ SeoDeeplinkCoordinatorActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                SeoDeeplinkCoordinatorActivity seoDeeplinkCoordinatorActivity = this.b;
                switch (i8) {
                    case 0:
                        int i9 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_type");
                    case 1:
                        int i10 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_city");
                    case 2:
                        int i11 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_search_query");
                    case 3:
                        int i12 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_menu_restaurant_id");
                    case 4:
                        int i13 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_menu_slug");
                    case 5:
                        int i14 = SeoDeeplinkCoordinatorActivity.t;
                        return (Intent) seoDeeplinkCoordinatorActivity.getIntent().getParcelableExtra("seo_menu_destination");
                    default:
                        int i15 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("original_deeplink");
                }
            }
        });
        final int i8 = 6;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.deeplinks.coordinator.a
            public final /* synthetic */ SeoDeeplinkCoordinatorActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                SeoDeeplinkCoordinatorActivity seoDeeplinkCoordinatorActivity = this.b;
                switch (i9) {
                    case 0:
                        int i10 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_type");
                    case 1:
                        int i11 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_city");
                    case 2:
                        int i12 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_search_query");
                    case 3:
                        int i13 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_menu_restaurant_id");
                    case 4:
                        int i14 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("seo_menu_slug");
                    case 5:
                        int i15 = SeoDeeplinkCoordinatorActivity.t;
                        return (Intent) seoDeeplinkCoordinatorActivity.getIntent().getParcelableExtra("seo_menu_destination");
                    default:
                        int i16 = SeoDeeplinkCoordinatorActivity.t;
                        return seoDeeplinkCoordinatorActivity.getIntent().getStringExtra("original_deeplink");
                }
            }
        });
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (((String) this.f41436l.getF87262a()) == null) {
            finish();
            return;
        }
        SearchLocationV3MetaData searchLocationV3MetaData = new SearchLocationV3MetaData(false, false, false, false, BusinessLine.Food, (String) this.f41437m.getF87262a());
        Intent intent = new Intent(this, (Class<?>) SearchLocationActivityV3.class);
        intent.putExtra("search_location_v3_meta_data", searchLocationV3MetaData);
        this.s.a(intent);
    }
}
