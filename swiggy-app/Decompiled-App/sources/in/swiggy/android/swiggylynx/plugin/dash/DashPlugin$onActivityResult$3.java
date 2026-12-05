package in.swiggy.android.swiggylynx.plugin.dash;

import android.content.Intent;
import android.os.Bundle;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.imCart.data.i;
import in.swiggy.android.swiggylynx.plugin.cart.address.add.AddNewAddressResponsePayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.dash.DashPlugin$onActivityResult$3", f = "DashPlugin.kt", l = {499, 504}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DashPlugin$onActivityResult$3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f65146a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f65147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f65148d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashPlugin$onActivityResult$3(c cVar, Intent intent, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f65147c = cVar;
        this.f65148d = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DashPlugin$onActivityResult$3(this.f65147c, this.f65148d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DashPlugin$onActivityResult$3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:35:0x0085  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a5  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        Object objB;
        Intent intent;
        Bundle extras;
        String str;
        String str2;
        SwiggyLynxWebView swiggyLynxWebView;
        c cVar = this.f65147c;
        androidx.camera.view.c cVar2 = cVar.f65172i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            l.b(obj);
            string = (cVar.f65167d == null || (intent = this.f65148d) == null || (extras = intent.getExtras()) == null) ? null : extras.getString(EditReceiverDetailsProcessor.KEY_ADDRESS_ID);
            if (string != null && string.length() != 0) {
                in.swiggy.android.imCart.data.persistance.b bVar = (in.swiggy.android.imCart.data.persistance.b) ((dagger.a) cVar2.f1977c).get();
                this.f65146a = string;
                this.b = 1;
                objB = bVar.b();
                if (objB != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            str2 = cVar.o;
            if (str2 != null) {
                if (string != null) {
                    swiggyLynxWebView = cVar.p;
                    if (swiggyLynxWebView != null) {
                        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
                        swiggyLynxWebView.a(str2, 1, "Failed to resolve address id for ADD_NEW_ADDRESS", aVar, aVar.serializer());
                    }
                } else {
                    swiggyLynxWebView = cVar.p;
                    if (swiggyLynxWebView != null) {
                        com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                        swiggyLynxWebView.a(str2, 1, "Failed to resolve address id for ADD_NEW_ADDRESS", aVar2, aVar2.serializer());
                    }
                }
            }
            return Unit.f87273a;
        }
        if (i2 == 1) {
            String str3 = this.f65146a;
            l.b(obj);
            objB = obj;
            string = str3;
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = this.f65146a;
            l.b(obj);
        }
        string = str;
        str2 = cVar.o;
        if (str2 != null) {
            if (string != null || string.length() == 0) {
                swiggyLynxWebView = cVar.p;
                if (swiggyLynxWebView != null) {
                    com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
                    swiggyLynxWebView.a(str2, 1, "Failed to resolve address id for ADD_NEW_ADDRESS", aVar3, aVar3.serializer());
                }
            } else {
                SwiggyLynxWebView swiggyLynxWebView2 = cVar.p;
                if (swiggyLynxWebView2 != null) {
                    swiggyLynxWebView2.b(str2, 0, null, new AddNewAddressResponsePayload(string, null), AddNewAddressResponsePayload.INSTANCE.serializer());
                }
            }
        }
        return Unit.f87273a;
        i iVar = (i) objB;
        if (iVar != null) {
            i iVarA = i.a(iVar, null, string, 16351);
            in.swiggy.android.imCart.data.persistance.b bVar2 = (in.swiggy.android.imCart.data.persistance.b) ((dagger.a) cVar2.f1977c).get();
            this.f65146a = string;
            this.b = 2;
            if (bVar2.d(iVarA) != coroutineSingletons) {
                str = string;
                string = str;
            }
            return coroutineSingletons;
        }
        str2 = cVar.o;
        if (str2 != null) {
            if (string != null) {
                swiggyLynxWebView = cVar.p;
                if (swiggyLynxWebView != null) {
                    com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
                    swiggyLynxWebView.a(str2, 1, "Failed to resolve address id for ADD_NEW_ADDRESS", aVar4, aVar4.serializer());
                }
            } else {
                swiggyLynxWebView = cVar.p;
                if (swiggyLynxWebView != null) {
                    com.swiggy.lynx.model.response.a aVar5 = com.swiggy.lynx.model.response.a.INSTANCE;
                    swiggyLynxWebView.a(str2, 1, "Failed to resolve address id for ADD_NEW_ADDRESS", aVar5, aVar5.serializer());
                }
            }
        }
        return Unit.f87273a;
    }
}
