package in.swiggy.android.imOverlay.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import in.swiggy.android.commonapp.databinding.g;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.compose.screen.host.w7;
import in.swiggy.android.imOverlay.f;
import in.swiggy.android.imOverlay.multivariant.MultiVariantItemImageHalfCard;
import in.swiggy.android.imOverlay.viewmodels.h;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayBundle;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayFragment;
import in.swiggy.dls.im.componentkit.items.t;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/imOverlay/ui/MiniOverlayWrapperActivity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/imOverlay/viewmodels/h;", "Lin/swiggy/android/commonapp/databinding/g;", "Lin/swiggy/dls/im/componentkit/items/t;", "<init>", "()V", "in/swiggy/android/feature/home/bookinghud/f", "instamart-overlay"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MiniOverlayWrapperActivity extends BaseMvvmActivity<h, g> implements t {
    public static final /* synthetic */ int y = 0;
    public io.reactivex.internal.disposables.a v;
    public androidx.activity.compose.internal.b w;
    public final w7 x;

    public MiniOverlayWrapperActivity() {
        super(f.activity_mini_overlay_wrapper, q.a(h.class));
        this.x = new w7(this, 3);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity
    public final void E0() {
        overridePendingTransition(in.swiggy.android.commonapp_kit.b.quick_overlay_fade_in, in.swiggy.android.commonapp_kit.b.quick_overlay_fade_out);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity
    public final void H0() {
        overridePendingTransition(in.swiggy.android.commonapp_kit.b.quick_overlay_fade_in, in.swiggy.android.commonapp_kit.b.quick_overlay_fade_out);
    }

    public final void U0(Intent intent) {
        Bundle extras;
        Bundle extras2 = intent.getExtras();
        String string = extras2 != null ? extras2.getString("screen_type") : null;
        if (string != null) {
            int iHashCode = string.hashCode();
            if (iHashCode != 563741914) {
                if (iHashCode != 881229192) {
                    if (iHashCode == 1952378597 && string.equals("split-page-overlay")) {
                        FragmentManager supportFragmentManager = getSupportFragmentManager();
                        SplitPageOverlayFragment.W1.getClass();
                        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(e.q());
                        if ((fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) && (extras = intent.getExtras()) != null) {
                            String string2 = extras.getString("page_type");
                            if (string2 == null) {
                                string2 = "";
                            }
                            String str = string2;
                            String string3 = extras.getString("product_id");
                            String string4 = extras.getString("enrichedUrl");
                            Serializable serializable = extras.getSerializable("parentData");
                            ArrayList arrayList = serializable instanceof ArrayList ? (ArrayList) serializable : null;
                            String string5 = extras.getString("screen_name");
                            if (string5 == null) {
                                string5 = "store-menu-instamart";
                            }
                            String str2 = string5;
                            HashMap map = new HashMap();
                            String string6 = extras.getString("oos_similar_items");
                            if (string6 != null) {
                                map.put("oos_similar_items", string6);
                            }
                            String string7 = extras.getString("parent_item_id");
                            if (string7 != null) {
                                map.put("parent_item_id", string7);
                            }
                            SplitPageOverlayFragment splitPageOverlayFragmentI = e.i(new SplitPageOverlayBundle(str, null, string3, null, string4, null, arrayList, str2, "MiniOverlayWrapperActivity", !map.isEmpty() ? map : null, 42));
                            q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
                            q1VarBeginTransaction.g(in.swiggy.android.imOverlay.e.container, splitPageOverlayFragmentI, e.q(), 1);
                            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                            return;
                        }
                        return;
                    }
                } else if (string.equals("static-info-presenter")) {
                    Fragment fragmentFindFragmentByTag2 = getSupportFragmentManager().findFragmentByTag("MultiVariantItemImageHalfCard");
                    if (fragmentFindFragmentByTag2 == null || !fragmentFindFragmentByTag2.isAdded()) {
                        int i2 = MultiVariantItemImageHalfCard.Z1;
                        in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.widgetlist.menufooter.di.a.E(intent.getExtras()), getSupportFragmentManager(), "MultiVariantItemImageHalfCard", false);
                        return;
                    }
                    return;
                }
            } else if (string.equals("mini-overlay")) {
                Fragment fragmentFindFragmentByTag3 = getSupportFragmentManager().findFragmentByTag("MiniMxnFragment");
                if (fragmentFindFragmentByTag3 == null || !fragmentFindFragmentByTag3.isAdded()) {
                    int i3 = MiniMxnFragment.f2;
                    in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.feature.fingerprint.e.f0(intent.getExtras()), getSupportFragmentManager(), "MiniMxnFragment", false);
                    return;
                }
                return;
            }
        }
        Fragment fragmentFindFragmentByTag4 = getSupportFragmentManager().findFragmentByTag("MiniOverlayFragment");
        if (fragmentFindFragmentByTag4 == null || !fragmentFindFragmentByTag4.isAdded()) {
            int i4 = MiniOverlayFragment.b2;
            in.swiggy.android.dodineoutwidgets.di.a.M(org.slf4j.helpers.g.B(intent.getExtras()), getSupportFragmentManager(), "MiniOverlayFragment", false);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((h) D0()).R3(getIntent().getExtras());
        getSupportFragmentManager().registerFragmentLifecycleCallbacks(this.x, false);
        Intent intent = getIntent();
        intent.getClass();
        U0(intent);
        androidx.activity.compose.internal.b bVar = new androidx.activity.compose.internal.b(this, 10);
        this.w = bVar;
        getOnBackPressedDispatcher().b(bVar, this);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        io.reactivex.internal.disposables.a aVar = this.v;
        if (aVar == null) {
            Intrinsics.l("disposableContainer");
            throw null;
        }
        io.reactivex.disposables.a aVar2 = aVar instanceof io.reactivex.disposables.a ? (io.reactivex.disposables.a) aVar : null;
        if (aVar2 != null) {
            aVar2.dispose();
        }
        androidx.activity.compose.internal.b bVar = this.w;
        if (bVar != null) {
            bVar.remove();
        }
        this.w = null;
        getSupportFragmentManager().unregisterFragmentLifecycleCallbacks(this.x);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        U0(intent);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        ((h) D0()).T3();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        ((h) D0()).S3();
    }
}
