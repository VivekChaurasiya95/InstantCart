package in.swiggy.android.imshoppinglist.fragments;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.fragments.j;
import in.swiggy.android.imshoppinglist.ShoppingListActivity;
import in.swiggy.android.imshoppinglist.viewmodels.ShoppingListUIState;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53064a;
    public final /* synthetic */ ShoppingListHalfCardFragment b;

    public /* synthetic */ d(ShoppingListHalfCardFragment shoppingListHalfCardFragment, int i2) {
        this.f53064a = i2;
        this.b = shoppingListHalfCardFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f53064a;
        ShoppingListHalfCardFragment shoppingListHalfCardFragment = this.b;
        switch (i2) {
            case 0:
                shoppingListHalfCardFragment.v1().U3(ShoppingListUIState.CAMERA_POPUP);
                shoppingListHalfCardFragment.v1().S3("snap");
                return Unit.f87273a;
            case 1:
                shoppingListHalfCardFragment.dismissAllowingStateLoss();
                shoppingListHalfCardFragment.O.invoke();
                shoppingListHalfCardFragment.v1().S3("say");
                return Unit.f87273a;
            case 2:
                EmptyList emptyList = EmptyList.f87280a;
                com.bumptech.glide.f.n(400L, new d(shoppingListHalfCardFragment, 3));
                Uri uri = Uri.parse("swiggy://imShoppingList?items=" + CollectionsKt.b0(emptyList, ",", null, null, new j(19), 30) + "&isCameraFlow=false");
                FragmentActivity activity = shoppingListHalfCardFragment.getActivity();
                AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
                if (appCompatActivity != null) {
                    Intent intent = new Intent(appCompatActivity, (Class<?>) ShoppingListActivity.class);
                    intent.setData(Uri.parse(uri.toString()));
                    Bundle arguments = shoppingListHalfCardFragment.getArguments();
                    if (arguments == null) {
                        arguments = new Bundle();
                    }
                    intent.putExtras(arguments);
                    shoppingListHalfCardFragment.startActivity(intent);
                }
                shoppingListHalfCardFragment.v1().S3("write");
                return Unit.f87273a;
            case 3:
                shoppingListHalfCardFragment.dismissAllowingStateLoss();
                return Unit.f87273a;
            case 4:
                return ShoppingListHalfCardFragment.u1(shoppingListHalfCardFragment);
            case 5:
                try {
                    in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                    dagger.a aVar = shoppingListHalfCardFragment.P;
                    if (aVar == null) {
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    }
                    String string = ((SharedPreferences) aVar.get()).getString("shopping_list_config", "{\"scanEnabled\": false,\n\"voiceEnabled\": true,\n\"writingEnabled\": true}");
                    if (string == null) {
                        string = "{\"scanEnabled\": false,\n\"voiceEnabled\": true,\n\"writingEnabled\": true}";
                    }
                    return (in.swiggy.android.composer.feature.shoppingList.data.b) dVarA.a(string, in.swiggy.android.composer.feature.shoppingList.data.b.class);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return (in.swiggy.android.composer.feature.shoppingList.data.b) in.swiggy.android.tejas.commons.utils.a.a().a("{\"scanEnabled\": false,\n\"voiceEnabled\": true,\n\"writingEnabled\": true}", in.swiggy.android.composer.feature.shoppingList.data.b.class);
                }
            default:
                shoppingListHalfCardFragment.dismissAllowingStateLoss();
                return Unit.f87273a;
        }
    }
}
