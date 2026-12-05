package in.swiggy.android.feature.fullscreenvideo;

import android.os.Bundle;
import androidx.fragment.app.q1;
import androidx.work.impl.model.j;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.constants.h;
import in.swiggy.android.s;
import in.swiggy.android.t;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/feature/fullscreenvideo/FullScreenPortraitVideoActivity;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "<init>", "()V", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FullScreenPortraitVideoActivity extends MvvmSwiggyBaseActivity {
    public static final /* synthetic */ int B = 0;
    public b A;

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        if (this.A == null) {
            if (this.w == null) {
                this.w = new a(this);
            }
            j jVar = this.w;
            jVar.getClass();
            a aVar = jVar instanceof a ? (a) jVar : null;
            this.A = aVar != null ? new b(aVar) : null;
        }
        return this.A;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return t.activity_full_screen_video;
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return h.a("FullScreenPortraitVideoActivity");
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(1024, 1024);
        setContentView(t.activity_full_screen_video);
        Bundle extras = getIntent().getExtras();
        String string = extras != null ? extras.getString("videoId") : null;
        Bundle extras2 = getIntent().getExtras();
        String string2 = extras2 != null ? extras2.getString("thumbnailId") : null;
        Bundle extras3 = getIntent().getExtras();
        String string3 = extras3 != null ? extras3.getString("cardId") : null;
        Bundle extras4 = getIntent().getExtras();
        String string4 = extras4 != null ? extras4.getString("orderId") : null;
        Bundle extras5 = getIntent().getExtras();
        float f2 = extras5 != null ? extras5.getFloat("video_volume") : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Bundle extras6 = getIntent().getExtras();
        long j2 = extras6 != null ? extras6.getLong("video_start_time") : 0L;
        Bundle extras7 = getIntent().getExtras();
        boolean z = extras7 != null ? extras7.getBoolean("isLandScape") : false;
        Bundle extras8 = getIntent().getExtras();
        boolean z2 = extras8 != null ? extras8.getBoolean("showFullScreenIcon") : false;
        Bundle extras9 = getIntent().getExtras();
        boolean z3 = extras9 != null ? extras9.getBoolean("isFromDoGallery") : false;
        if (bundle == null) {
            q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            int i2 = s.controller_container;
            int i3 = FullScreenVideoFragment.A0;
            q1VarBeginTransaction.j(i2, in.swiggy.android.commonapp.navigator.e.v(string, string2, string3, string4, f2, j2, z, z2, z3), null);
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        }
    }
}
