package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.os.Handler;
import android.os.Looper;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.im.userPrefrence.CampaignEntity;
import in.swiggy.android.tejas.im.userPrefrence.CompositeWidgetPreferenceEntity;
import java.net.UnknownHostException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.instamart.item.grid.viewModel.CompositeItemViewModel$updateUserPreferences$1", f = "CompositeItemViewModel.kt", l = {192}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CompositeItemViewModel$updateUserPreferences$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74144a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f74145c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompositeItemViewModel$updateUserPreferences$1(String str, q qVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = str;
        this.f74145c = qVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CompositeItemViewModel$updateUserPreferences$1(this.b, this.f74145c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CompositeItemViewModel$updateUserPreferences$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        q qVar = this.f74145c;
        ObservableBoolean observableBoolean = qVar.f74278k;
        in.swiggy.android.widget.instamart.item.dependencies.a aVar = qVar.f74277j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f74144a;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                in.swiggy.android.tejas.im.userPrefrence.j jVar = in.swiggy.android.tejas.im.userPrefrence.j.INSTANCE;
                String str = this.b;
                jVar.getClass();
                in.swiggy.android.tejas.im.userPrefrence.l lVar = new in.swiggy.android.tejas.im.userPrefrence.l(kotlin.collections.z.c(new CompositeWidgetPreferenceEntity("ENTITY_TYPE_CAMPAIGN", new CampaignEntity(str))), null);
                in.swiggy.android.instamart.usecase.c cVar = aVar.f74135m;
                this.f74144a = 1;
                obj = cVar.a(lVar, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                string = "";
            } else {
                observableBoolean.f(false);
                string = aVar.f74130h.getString(in.swiggy.android.widget_instamart_item.g.please_try_again);
            }
        } catch (Exception e2) {
            observableBoolean.f(false);
            string = e2 instanceof UnknownHostException ? aVar.f74130h.getString(in.swiggy.android.widget_instamart_item.g.no_internet_error_message) : aVar.f74130h.getString(in.swiggy.android.widget_instamart_item.g.please_try_again);
        }
        if (string != null && !StringsKt.T(string)) {
            new Handler(Looper.getMainLooper()).post(new in.swiggy.android.imshoppinglist.shoppingListV2.popup.f(3, qVar, string));
        }
        return Unit.f87273a;
    }
}
