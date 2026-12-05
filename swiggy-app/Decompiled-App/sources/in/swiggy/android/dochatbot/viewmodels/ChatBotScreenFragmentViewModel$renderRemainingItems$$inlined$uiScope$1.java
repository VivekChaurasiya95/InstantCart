package in.swiggy.android.dochatbot.viewmodels;

import androidx.lifecycle.MutableLiveData;
import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dochatbot.viewmodels.ChatBotScreenFragmentViewModel$renderRemainingItems$$inlined$uiScope$1", f = "ChatBotScreenFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class ChatBotScreenFragmentViewModel$renderRemainingItems$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f45612a;
    public final /* synthetic */ x b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBotScreenFragmentViewModel$renderRemainingItems$$inlined$uiScope$1(x xVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = xVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ChatBotScreenFragmentViewModel$renderRemainingItems$$inlined$uiScope$1 chatBotScreenFragmentViewModel$renderRemainingItems$$inlined$uiScope$1 = new ChatBotScreenFragmentViewModel$renderRemainingItems$$inlined$uiScope$1(this.b, dVar);
        chatBotScreenFragmentViewModel$renderRemainingItems$$inlined$uiScope$1.f45612a = obj;
        return chatBotScreenFragmentViewModel$renderRemainingItems$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChatBotScreenFragmentViewModel$renderRemainingItems$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        String str;
        in.swiggy.android.tejas.feature.bot.a aVarA;
        LabelEntity labelEntityB;
        SearchLabel data;
        SearchLabel data2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        x xVar = this.b;
        in.swiggy.android.donetwork.repositories.b bVar = xVar.f45691m;
        MutableLiveData mutableLiveData2 = xVar.c1;
        String str2 = bVar.b;
        String str3 = bVar.f47197a;
        int size = xVar.V3().size();
        if (!xVar.c2) {
            for (ListingCardEntity listingCardEntity : xVar.A1) {
                int i2 = size + 1;
                in.swiggy.android.viewmodelfactoryutils.l lVar = xVar.z;
                String text = null;
                if (lVar == null) {
                    Intrinsics.l("viewModelFactory");
                    throw null;
                }
                in.swiggy.android.mvvm.base.a aVarB = in.swiggy.android.viewmodelfactoryutils.e.b(lVar, i2, listingCardEntity, xVar.V3(), p0.e(new Pair(kotlin.jvm.internal.q.a(in.swiggy.android.mxn.grid.nativemxn.u.class), WidgetVariant.VARIANT_AI_BOT)), xVar.v, null, null, 96);
                if (aVarB != null) {
                    xVar.V3().add(aVarB);
                    xVar.c4();
                    if (aVarB instanceof e) {
                        in.swiggy.android.dochatbot.events.f fVarT3 = xVar.T3();
                        String str4 = (String) mutableLiveData2.getValue();
                        if (str4 == null) {
                            str4 = "";
                        }
                        String str5 = str3 == null ? str2 : str3;
                        LabelEntity labelEntityB2 = ((e) aVarB).b.a().b();
                        if (labelEntityB2 != null && (data2 = labelEntityB2.getData()) != null) {
                            text = data2.getText();
                        }
                        if (text == null) {
                            text = "";
                        }
                        String str6 = xVar.f45689k;
                        String str7 = xVar.t;
                        String str8 = str7 != null ? str7 : "";
                        int size2 = xVar.V3().size() - 1;
                        mutableLiveData = mutableLiveData2;
                        str = str3;
                        switch (fVarT3.f45521a) {
                            case 0:
                                str2.getClass();
                                str5.getClass();
                                str6.getClass();
                                String string = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str8), new Pair("conversation_id", str4), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str2), new Pair("parent_message_id", str5), new Pair("message", text))));
                                string.getClass();
                                fVarT3.b.a(fVarT3.b.s(str6, "message", "Like-Dislike", size2 + 1, string, p0.c()));
                                break;
                            default:
                                str2.getClass();
                                str5.getClass();
                                str6.getClass();
                                String string2 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("entry_source", str8), new Pair("conversation_id", str4), new Pair(Constants.MessagePayloadKeys.MSGID_SERVER, str2), new Pair("parent_message_id", str5), new Pair("message", text))));
                                string2.getClass();
                                fVarT3.b.a(fVarT3.b.s(str6, "message", "Like-Dislike", size2 + 1, string2, p0.c()));
                                break;
                        }
                    } else {
                        mutableLiveData = mutableLiveData2;
                        str = str3;
                        if (aVarB instanceof in.swiggy.android.widget_item_dinersone_restaurant_kit.h) {
                            in.swiggy.android.widget_item_dinersone_restaurant_kit.h hVar = (in.swiggy.android.widget_item_dinersone_restaurant_kit.h) aVarB;
                            String str9 = (String) mutableLiveData.getValue();
                            String str10 = str9 == null ? "" : str9;
                            in.swiggy.android.tejas.feature.bot.b bVar2 = (in.swiggy.android.tejas.feature.bot.b) xVar.y1.b;
                            if (bVar2 != null && (aVarA = bVar2.a()) != null && (labelEntityB = aVarA.b()) != null && (data = labelEntityB.getData()) != null) {
                                text = data.getText();
                            }
                            if (text == null) {
                                text = "";
                            }
                            String str11 = xVar.t;
                            str3 = str;
                            hVar.X(new in.swiggy.swiggy.mxn_kit.dineout.a(str10, str2, str3, text, System.currentTimeMillis(), xVar.Y1 - xVar.X1, str11 == null ? "" : str11));
                        }
                    }
                    str3 = str;
                } else {
                    mutableLiveData = mutableLiveData2;
                }
                mutableLiveData2 = mutableLiveData;
                size = i2;
            }
            xVar.K.f(4);
            xVar.f2.invoke(new Integer(xVar.V3().size() - 1), new Integer(0));
            xVar.d4();
        }
        return Unit.f87273a;
    }
}
