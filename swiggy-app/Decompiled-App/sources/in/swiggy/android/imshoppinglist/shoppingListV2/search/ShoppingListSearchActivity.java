package in.swiggy.android.imshoppinglist.shoppingListV2.search;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.activity.u;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.fragment.app.d1;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;
import in.swiggy.android.imshoppinglist.shoppingListV2.popup.k;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\bB\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/imshoppinglist/shoppingListV2/search/ShoppingListSearchActivity;", "Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/imshoppinglist/shoppingListV2/search/j;", "Lin/swiggy/android/imshoppinglist/databinding/b;", "Ldagger/android/d;", "Landroidx/fragment/app/d1;", "Lin/swiggy/android/imshoppinglist/shoppingListV2/popup/k;", "Lin/swiggy/android/commonapp_kit/discovery/a;", "Lin/swiggy/android/imshoppinglist/shoppingListV2/popup/h;", "<init>", "()V", "im-shopping-list"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListSearchActivity extends BaseMvvmActivity<j, in.swiggy.android.imshoppinglist.databinding.b> implements d1, k, in.swiggy.android.commonapp_kit.discovery.a, in.swiggy.android.imshoppinglist.shoppingListV2.popup.h {
    public static final /* synthetic */ int w = 0;
    public dagger.a v;

    public ShoppingListSearchActivity() {
        super(in.swiggy.android.imshoppinglist.e.activity_shopping_list_search, q.a(j.class));
    }

    @Override // in.swiggy.android.imshoppinglist.shoppingListV2.popup.h
    public final void N(String str, String str2) {
        str.getClass();
        ((j) D0()).Y3(str);
    }

    @Override // in.swiggy.android.commonapp_kit.discovery.a
    public final String j() {
        return ((j) D0()).j();
    }

    @Override // androidx.fragment.app.d1
    public final void onBackStackChanged() {
        dagger.a aVar = this.v;
        if (aVar == null) {
            Intrinsics.l("searchService");
            throw null;
        }
        ((j) D0()).W3(((in.swiggy.android.imshoppinglist.shoppingListV2.search.service.e) ((in.swiggy.android.imshoppinglist.shoppingListV2.search.service.a) aVar.get())).l());
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ViewStub viewStub;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        u.b(this);
        dagger.a aVar = this.v;
        if (aVar == null) {
            Intrinsics.l("searchService");
            throw null;
        }
        ((in.swiggy.android.imshoppinglist.shoppingListV2.search.service.e) ((in.swiggy.android.imshoppinglist.shoppingListV2.search.service.a) aVar.get())).f(((j) D0()).T3());
        j jVar = (j) D0();
        Intent intent = getIntent();
        intent.getClass();
        jVar.V3(intent);
        dagger.a aVar2 = this.v;
        if (aVar2 == null) {
            Intrinsics.l("searchService");
            throw null;
        }
        ((in.swiggy.android.imshoppinglist.shoppingListV2.search.service.e) ((in.swiggy.android.imshoppinglist.shoppingListV2.search.service.a) aVar2.get())).e();
        getSupportFragmentManager().addOnBackStackChangedListener(this);
        if (!((j) D0()).S3() && (viewStub = (ViewStub) ((in.swiggy.android.imshoppinglist.databinding.b) C0()).x.f6552a) != null) {
            viewStub.inflate();
        }
        com.facebook.appevents.c.b0(getWindow(), false);
        LinearLayout linearLayout = ((in.swiggy.android.imshoppinglist.databinding.b) C0()).y;
        in.swiggy.android.docamerapaybill.fragments.a aVar3 = new in.swiggy.android.docamerapaybill.fragments.a(17);
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(linearLayout, aVar3);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity, in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        getSupportFragmentManager().removeOnBackStackChangedListener(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        ((j) D0()).V3(intent);
    }

    @Override // in.swiggy.android.imshoppinglist.shoppingListV2.popup.k
    public final void q() {
        ((j) D0()).Z3();
        dagger.a aVar = this.v;
        if (aVar != null) {
            ((in.swiggy.android.imshoppinglist.shoppingListV2.search.service.e) ((in.swiggy.android.imshoppinglist.shoppingListV2.search.service.a) aVar.get())).g();
        } else {
            Intrinsics.l("searchService");
            throw null;
        }
    }

    @Override // in.swiggy.android.imshoppinglist.shoppingListV2.popup.k
    public final void u() {
        ((j) D0()).a4();
        finish();
    }
}
