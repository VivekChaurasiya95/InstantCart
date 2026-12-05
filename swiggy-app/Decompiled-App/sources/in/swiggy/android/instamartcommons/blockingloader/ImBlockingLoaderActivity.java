package in.swiggy.android.instamartcommons.blockingloader;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.airbnb.lottie.d0;
import com.airbnb.lottie.j;
import com.airbnb.lottie.n;
import com.airbnb.lottie.z;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.deeplink.interfaces.f;
import in.swiggy.android.instamartcommons.e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/instamartcommons/blockingloader/ImBlockingLoaderActivity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/instamartcommons/blockingloader/c;", "Lin/swiggy/android/instamartcommons/databinding/a;", "Lin/swiggy/android/commoninterfaces/c;", "Lin/swiggy/android/deeplink/interfaces/f;", "<init>", "()V", "instamart-commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImBlockingLoaderActivity extends BaseMvvmActivity<c, in.swiggy.android.instamartcommons.databinding.a> implements in.swiggy.android.commoninterfaces.c, f {
    public static final /* synthetic */ int y = 0;
    public dagger.a v;
    public boolean w;
    public final Lazy x;

    public ImBlockingLoaderActivity() {
        super(e.activity_im_blocking_loader, q.a(c.class));
        this.x = LazyKt.lazy(new b(this, 0));
    }

    public static final void U0(ImBlockingLoaderActivity imBlockingLoaderActivity) {
        if (imBlockingLoaderActivity.w) {
            return;
        }
        imBlockingLoaderActivity.w = true;
        Bundle extras = imBlockingLoaderActivity.getIntent().getExtras();
        String string = extras != null ? extras.getString("redirect_url") : null;
        if (string != null && string.length() != 0) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(string));
            dagger.a aVar = imBlockingLoaderActivity.v;
            if (aVar == null) {
                Intrinsics.l("deepLinkHandler");
                throw null;
            }
            Intent intentB = ((in.swiggy.android.deeplink.c) aVar.get()).b(intent);
            if (intentB != null) {
                Bundle extras2 = imBlockingLoaderActivity.getIntent().getExtras();
                if (extras2 == null) {
                    extras2 = new Bundle();
                }
                Bundle bundle = new Bundle(extras2);
                bundle.remove("redirect_url");
                intentB.putExtras(bundle);
                if (!intentB.hasExtra("source_screen")) {
                    intentB.putExtra("source_screen", imBlockingLoaderActivity.h0());
                }
                imBlockingLoaderActivity.startActivity(intentB);
            } else {
                dagger.a aVar2 = imBlockingLoaderActivity.v;
                if (aVar2 == null) {
                    Intrinsics.l("deepLinkHandler");
                    throw null;
                }
                Object obj = aVar2.get();
                obj.getClass();
                ((in.swiggy.android.deeplink.c) obj).a(intent, imBlockingLoaderActivity, true);
            }
        }
        imBlockingLoaderActivity.finish();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity
    public final Transition O0() {
        return Transition.NO_ANIMATION;
    }

    @Override // in.swiggy.android.deeplink.interfaces.f
    public final String h0() {
        String stringExtra = getIntent().getStringExtra("source_screen");
        return stringExtra == null ? "deeplink" : stringExtra;
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d0 d0VarK = n.k(this, (String) this.x.getF87262a());
        final int i2 = 1;
        d0VarK.b(new z(this) { // from class: in.swiggy.android.instamartcommons.blockingloader.a
            public final /* synthetic */ ImBlockingLoaderActivity b;

            {
                this.b = this;
            }

            @Override // com.airbnb.lottie.z
            public final void onResult(Object obj) {
                switch (i2) {
                    case 0:
                        int i3 = ImBlockingLoaderActivity.y;
                        com.bumptech.glide.f.n(3000L, new ImBlockingLoaderActivity$onCreate$2$1(0, this.b, ImBlockingLoaderActivity.class, "redirectAndFinish", "redirectAndFinish()V", 0));
                        break;
                    default:
                        int i4 = ImBlockingLoaderActivity.y;
                        ImBlockingLoaderActivity imBlockingLoaderActivity = this.b;
                        ((in.swiggy.android.instamartcommons.databinding.a) imBlockingLoaderActivity.C0()).w.setVisibility(8);
                        ((in.swiggy.android.instamartcommons.databinding.a) imBlockingLoaderActivity.C0()).x.setComposition((j) obj);
                        ((in.swiggy.android.instamartcommons.databinding.a) imBlockingLoaderActivity.C0()).x.setRepeatCount(0);
                        ((in.swiggy.android.instamartcommons.databinding.a) imBlockingLoaderActivity.C0()).x.c(new androidx.camera.view.n(imBlockingLoaderActivity, 18));
                        ((in.swiggy.android.instamartcommons.databinding.a) imBlockingLoaderActivity.C0()).x.j();
                        break;
                }
            }
        });
        final int i3 = 0;
        d0VarK.a(new z(this) { // from class: in.swiggy.android.instamartcommons.blockingloader.a
            public final /* synthetic */ ImBlockingLoaderActivity b;

            {
                this.b = this;
            }

            @Override // com.airbnb.lottie.z
            public final void onResult(Object obj) {
                switch (i3) {
                    case 0:
                        int i4 = ImBlockingLoaderActivity.y;
                        com.bumptech.glide.f.n(3000L, new ImBlockingLoaderActivity$onCreate$2$1(0, this.b, ImBlockingLoaderActivity.class, "redirectAndFinish", "redirectAndFinish()V", 0));
                        break;
                    default:
                        int i5 = ImBlockingLoaderActivity.y;
                        ImBlockingLoaderActivity imBlockingLoaderActivity = this.b;
                        ((in.swiggy.android.instamartcommons.databinding.a) imBlockingLoaderActivity.C0()).w.setVisibility(8);
                        ((in.swiggy.android.instamartcommons.databinding.a) imBlockingLoaderActivity.C0()).x.setComposition((j) obj);
                        ((in.swiggy.android.instamartcommons.databinding.a) imBlockingLoaderActivity.C0()).x.setRepeatCount(0);
                        ((in.swiggy.android.instamartcommons.databinding.a) imBlockingLoaderActivity.C0()).x.c(new androidx.camera.view.n(imBlockingLoaderActivity, 18));
                        ((in.swiggy.android.instamartcommons.databinding.a) imBlockingLoaderActivity.C0()).x.j();
                        break;
                }
            }
        });
    }

    @Override // in.swiggy.android.commoninterfaces.c
    public final String s() {
        return "item-pass-loader";
    }
}
