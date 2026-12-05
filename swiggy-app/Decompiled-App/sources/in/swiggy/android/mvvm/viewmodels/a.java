package in.swiggy.android.mvvm.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.fragments.ActiveConversationHalfFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.base.g {
    public in.swiggy.android.mvvm.e D;
    public final in.swiggy.android.mvvm.services.a E;
    public final ObservableBoolean F;
    public final ObservableArrayList G;
    public List H;
    public final ArrayList I;

    public a(in.swiggy.android.mvvm.services.a aVar) {
        aVar.getClass();
        this.E = aVar;
        this.F = new ObservableBoolean(false);
        this.G = new ObservableArrayList();
        this.I = new ArrayList();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        ActiveConversationHalfFragment activeConversationHalfFragment = this.E.f57902e;
        if (activeConversationHalfFragment != null) {
            activeConversationHalfFragment.w1();
        }
        List list = in.swiggy.android.feature.chatbubble.a.b;
        if (list != null) {
            p4(list);
        }
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
    }

    public final void p4(List list) {
        list.getClass();
        ObservableArrayList observableArrayList = this.G;
        observableArrayList.clear();
        int size = list.size();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.I;
            if (i2 >= size) {
                b4().a(b4().t("floating-chat", "floating-chat-notification", arrayList.toString(), 9999));
                return;
            }
            in.swiggy.android.tejas.feature.chathead.models.a aVar = (in.swiggy.android.tejas.feature.chathead.models.a) list.get(i2);
            List conversations = aVar.getConversations();
            if (conversations != null) {
                Iterator it = conversations.iterator();
                while (it.hasNext()) {
                    String id = ((in.swiggy.android.tejas.feature.chathead.models.c) it.next()).getId();
                    if (id != null) {
                        arrayList.add(id);
                    }
                }
            }
            in.swiggy.android.mvvm.e eVar = this.D;
            if (eVar == null) {
                Intrinsics.l("injectService");
                throw null;
            }
            in.swiggy.android.mvvm.viewmodels.account.b bVar = new in.swiggy.android.mvvm.viewmodels.account.b(aVar, this.E, eVar);
            in.swiggy.android.mvvm.e eVar2 = this.D;
            if (eVar2 == null) {
                Intrinsics.l("injectService");
                throw null;
            }
            ((w1) eVar2.f57536a).Z(bVar);
            observableArrayList.add(bVar);
            if (observableArrayList.size() > 0) {
                this.F.f(true);
            }
            i2++;
        }
    }
}
