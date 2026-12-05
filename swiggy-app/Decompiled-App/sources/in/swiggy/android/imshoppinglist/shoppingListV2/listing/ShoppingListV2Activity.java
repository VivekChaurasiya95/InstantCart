package in.swiggy.android.imshoppinglist.shoppingListV2.listing;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.activity.u;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.imCart.operations.BulkAdditionType;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.PageType;
import in.swiggy.android.imshoppinglist.shoppingListV2.popup.k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.flow.j0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/imshoppinglist/shoppingListV2/listing/ShoppingListV2Activity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/imshoppinglist/shoppingListV2/listing/j;", "Lin/swiggy/android/commonapp/databinding/g;", "Ldagger/android/d;", "Lin/swiggy/android/imshoppinglist/shoppingListV2/popup/k;", "Lin/swiggy/android/imCart/halfcard/a;", "Lin/swiggy/android/imshoppinglist/shoppingListV2/popup/h;", "<init>", "()V", "im-shopping-list"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListV2Activity extends BaseMvvmActivity<j, in.swiggy.android.commonapp.databinding.g> implements k, in.swiggy.android.imCart.halfcard.a, in.swiggy.android.imshoppinglist.shoppingListV2.popup.h {
    public dagger.a v;
    public dagger.a w;

    public ShoppingListV2Activity() {
        super(in.swiggy.android.imshoppinglist.e.activity_shopping_list_v2, q.a(j.class));
    }

    @Override // in.swiggy.android.imshoppinglist.shoppingListV2.popup.h
    public final void N(String str, String str2) {
        str.getClass();
        j0 j0Var = in.swiggy.android.commonapp_kit.feature.instamart.shoppingListV2.listing.a.f31847a;
        dagger.a aVar = this.w;
        if (aVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        in.swiggy.android.commonapp_kit.feature.instamart.shoppingListV2.listing.a.a((in.swiggy.android.mvvm.services.k) obj, str, str2);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity
    public final Transition O0() {
        Bundle extras = getIntent().getExtras();
        Object obj = extras != null ? extras.get("key_page_type") : null;
        return (obj instanceof PageType ? (PageType) obj : null) == PageType.FULL_SCREEN ? Transition.RIGHT_IN_RIGHT_OUT : Transition.NO_ANIMATION;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        u.b(this);
        dagger.a aVar = this.v;
        if (aVar == null) {
            Intrinsics.l("listingService");
            throw null;
        }
        ((in.swiggy.android.imshoppinglist.shoppingListV2.listing.service.b) ((in.swiggy.android.imshoppinglist.shoppingListV2.listing.service.a) aVar.get())).e(((j) D0()).T3());
        ((j) D0()).f57508a = getIntent().getExtras();
        ((j) D0()).W3();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        ((j) D0()).V3(intent.getExtras());
    }

    @Override // in.swiggy.android.imshoppinglist.shoppingListV2.popup.k
    public final void q() {
        ((j) D0()).R3(BulkAdditionType.MERGE);
    }

    @Override // in.swiggy.android.imshoppinglist.shoppingListV2.popup.k
    public final void u() {
        ((j) D0()).Y3("cancel");
        dagger.a aVar = this.v;
        if (aVar != null) {
            ((in.swiggy.android.imshoppinglist.shoppingListV2.listing.service.b) ((in.swiggy.android.imshoppinglist.shoppingListV2.listing.service.a) aVar.get())).f();
        } else {
            Intrinsics.l("listingService");
            throw null;
        }
    }
}
