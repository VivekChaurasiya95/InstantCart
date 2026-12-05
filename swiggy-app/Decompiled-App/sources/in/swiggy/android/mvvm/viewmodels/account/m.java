package in.swiggy.android.mvvm.viewmodels.account;

import android.content.Context;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.feature.chatbubble.FloatingBubbleService;
import in.swiggy.android.feature.chatbubble.v2.ui.MultiChatV2BottomSheetFragment;
import in.swiggy.android.fragments.ActiveConversationHalfFragment;
import in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetDialogFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends in.swiggy.android.base.g {
    public final in.swiggy.android.activityservices.impl.d D;
    public final in.swiggy.android.feature.chatbubble.v2.manager.f E;
    public final ArrayList F;

    public m(in.swiggy.android.activityservices.impl.d dVar, in.swiggy.android.feature.chatbubble.v2.manager.f fVar) {
        dVar.getClass();
        fVar.getClass();
        this.D = dVar;
        this.E = fVar;
        this.F = new ArrayList();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) this.D.f12629a;
        FragmentManager supportFragmentManager = mVar.getSupportFragmentManager();
        if (in.swiggy.android.feature.chatbubble.v2.manager.b.f47910h) {
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("MultiChatV2BottomSheetFragment");
            if ((fragmentFindFragmentByTag instanceof MultiChatV2BottomSheetFragment ? (MultiChatV2BottomSheetFragment) fragmentFindFragmentByTag : null) == null) {
                MultiChatV2BottomSheetFragment multiChatV2BottomSheetFragment = new MultiChatV2BottomSheetFragment();
                Context applicationContext = mVar.getF30397e().getApplicationContext();
                applicationContext.getClass();
                w1 w1Var = (w1) ((SwiggyApplication) ((CommonAppApplication) applicationContext)).u();
                multiChatV2BottomSheetFragment.x1 = (dagger.android.c) w1Var.o5.get();
                multiChatV2BottomSheetFragment.A1 = w1Var.i8;
                multiChatV2BottomSheetFragment.Z1 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                in.swiggy.android.dodineoutwidgets.di.a.M(multiChatV2BottomSheetFragment, supportFragmentManager, "MultiChatV2BottomSheetFragment", false);
            }
        } else {
            int i2 = ActiveConversationHalfFragment.e1;
            Fragment fragmentFindFragmentByTag2 = supportFragmentManager.findFragmentByTag("ActiveConversationHalfFragment");
            if ((fragmentFindFragmentByTag2 instanceof ActiveConversationHalfFragment ? (ActiveConversationHalfFragment) fragmentFindFragmentByTag2 : null) == null) {
                ActiveConversationHalfFragment activeConversationHalfFragment = new ActiveConversationHalfFragment();
                activeConversationHalfFragment.setArguments(CustomBottomSheetDialogFragment.u1(true, false, false));
                Context applicationContext2 = mVar.getF30397e().getApplicationContext();
                applicationContext2.getClass();
                ((w1) ((SwiggyApplication) ((CommonAppApplication) applicationContext2)).u()).b0(activeConversationHalfFragment);
                activeConversationHalfFragment.w1();
                in.swiggy.android.dodineoutwidgets.di.a.M(activeConversationHalfFragment, supportFragmentManager, "ActiveConversationHalfFragment", false);
            }
        }
        WindowManager windowManager = FloatingBubbleService.f47837l;
        com.facebook.appevents.internal.e.D();
    }

    @Override // in.swiggy.android.base.g
    public final void n4() throws JSONException {
        if (in.swiggy.android.feature.chatbubble.v2.manager.b.f47910h) {
            List<in.swiggy.android.tejas.feature.chathead.models.v2.f> list = (List) this.E.f47925f.getValue();
            JSONObject jSONObject = new JSONObject();
            for (in.swiggy.android.tejas.feature.chathead.models.v2.f fVar : list) {
                String strC = fVar.c();
                if (strC != null) {
                    Integer numJ = fVar.j();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("unread_message_count", numJ);
                    jSONObject.put(strC, jSONObject2);
                }
            }
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            b4().a(b4().f(9999, "floating-chat", "floating-chat-listing", "-", string));
            return;
        }
        List listA = in.swiggy.android.feature.chatbubble.a.a();
        int size = listA.size();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.F;
            if (i2 >= size) {
                String string2 = arrayList.toString();
                string2.getClass();
                b4().a(b4().f(9999, "floating-chat", "floating-chat-listing", string2, "-"));
                return;
            }
            List conversations = ((in.swiggy.android.tejas.feature.chathead.models.a) listA.get(i2)).getConversations();
            if (conversations != null) {
                Iterator it = conversations.iterator();
                while (it.hasNext()) {
                    String id = ((in.swiggy.android.tejas.feature.chathead.models.c) it.next()).getId();
                    if (id != null) {
                        arrayList.add(id);
                    }
                }
            }
            i2++;
        }
    }
}
