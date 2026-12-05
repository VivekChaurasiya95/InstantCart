package androidx.lifecycle.viewmodel.navigation3;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import defpackage.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000e\u001a\u00020\u000b*\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"", "T", "Landroidx/lifecycle/ViewModelStoreOwner;", "viewModelStoreOwner", "Lkotlin/Function0;", "", "removeViewModelStoreOnPop", "Landroidx/lifecycle/viewmodel/navigation3/ViewModelStoreNavEntryDecorator;", "rememberViewModelStoreNavEntryDecorator", "(Landroidx/lifecycle/ViewModelStoreOwner;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/m;II)Landroidx/lifecycle/viewmodel/navigation3/ViewModelStoreNavEntryDecorator;", "Landroidx/lifecycle/ViewModelStore;", "Landroidx/lifecycle/viewmodel/navigation3/EntryViewModel;", "getEntryViewModel$ViewModelStoreNavEntryDecoratorKt__ViewModelStoreNavEntryDecoratorKt", "(Landroidx/lifecycle/ViewModelStore;)Landroidx/lifecycle/viewmodel/navigation3/EntryViewModel;", "getEntryViewModel", "lifecycle-viewmodel-navigation3"}, k = 5, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE, xs = "androidx/lifecycle/viewmodel/navigation3/ViewModelStoreNavEntryDecoratorKt")
final /* synthetic */ class ViewModelStoreNavEntryDecoratorKt__ViewModelStoreNavEntryDecoratorKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryViewModel getEntryViewModel$ViewModelStoreNavEntryDecoratorKt__ViewModelStoreNavEntryDecoratorKt(ViewModelStore viewModelStore) {
        ViewModelProvider.Companion companion = ViewModelProvider.INSTANCE;
        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
        initializerViewModelFactoryBuilder.addInitializer(q.a(EntryViewModel.class), new c());
        return (EntryViewModel) ViewModelProvider.Companion.create$default(companion, viewModelStore, initializerViewModelFactoryBuilder.build(), (CreationExtras) null, 4, (Object) null).get(q.a(EntryViewModel.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryViewModel getEntryViewModel$lambda$0$0$ViewModelStoreNavEntryDecoratorKt__ViewModelStoreNavEntryDecoratorKt(CreationExtras creationExtras) {
        return new EntryViewModel();
    }

    @NotNull
    public static final <T> ViewModelStoreNavEntryDecorator<T> rememberViewModelStoreNavEntryDecorator(ViewModelStoreOwner viewModelStoreOwner, Function0<Boolean> function0, m mVar, int i2, int i3) {
        if ((i3 & 1) != 0 && (viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent(mVar, LocalViewModelStoreOwner.$stable)) == null) {
            e.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            return null;
        }
        if ((i3 & 2) != 0) {
            function0 = ViewModelStoreNavEntryDecoratorDefaults.INSTANCE.removeViewModelStoreOnPop(mVar, 6);
        }
        h1 h1VarW = t.w(function0, mVar);
        i0 i0Var = (i0) mVar;
        boolean zG = i0Var.g(h1VarW) | i0Var.g(viewModelStoreOwner);
        Object objU = i0Var.U();
        if (zG || objU == l.f6605a) {
            objU = new ViewModelStoreNavEntryDecorator(viewModelStoreOwner.getViewModelStore(), function0);
            i0Var.t0(objU);
        }
        return (ViewModelStoreNavEntryDecorator) objU;
    }
}
