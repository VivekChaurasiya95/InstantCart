package in.swiggy.android.swiggylynx.plugin.groupcart;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.grouporder.GroupOrderInteractionFragment;
import in.swiggy.grouporder.states.InteractionType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface d extends com.swiggy.lynx.plugin.a {

    @NotNull
    public static final c Companion = c.f65367a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        f fVar = cVar.f26938c;
        fVar.getClass();
        String groupCartId = ((GroupCartPluginPayload) fVar).getGroupCartId();
        if (groupCartId == null) {
            String str = cVar.b;
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str, 1, "groupCartId unavailable", aVar, aVar.serializer());
            return;
        }
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        Companion.getClass();
        if (Intrinsics.e(dVar, c.b)) {
            try {
                FragmentManager supportFragmentManager = ((b) this).f65366c.getSupportFragmentManager();
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("GroupOrderInteractionFragment");
                GroupOrderInteractionFragment groupOrderInteractionFragment = fragmentFindFragmentByTag instanceof GroupOrderInteractionFragment ? (GroupOrderInteractionFragment) fragmentFindFragmentByTag : null;
                if (groupOrderInteractionFragment == null) {
                    groupOrderInteractionFragment = new GroupOrderInteractionFragment();
                    groupOrderInteractionFragment.x1(InteractionType.INVITE_MORE);
                }
                if (!groupOrderInteractionFragment.isAdded()) {
                    in.swiggy.android.dodineoutwidgets.di.a.M(groupOrderInteractionFragment, supportFragmentManager, "GroupOrderInteractionFragment", false);
                }
                String str2 = cVar.b;
                com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str2, null, aVar2, aVar2.serializer(), 6);
            } catch (Exception e2) {
                w.l("GroupCartPlugin", e2);
                String str3 = cVar.b;
                com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
                swiggyLynxWebView.a(str3, 1, "Failed to process group cart request", aVar3, aVar3.serializer());
            }
        }
        if (Intrinsics.e(dVar, c.f65368c)) {
            b bVar = (b) this;
            try {
                bVar.b.k(bVar.f65366c, groupCartId);
                String str4 = cVar.b;
                com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
                com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str4, null, aVar4, aVar4.serializer(), 6);
            } catch (Exception e3) {
                w.l("GroupCartPlugin", e3);
                String str5 = cVar.b;
                com.swiggy.lynx.model.response.a aVar5 = com.swiggy.lynx.model.response.a.INSTANCE;
                swiggyLynxWebView.a(str5, 1, "Failed to process group cart request", aVar5, aVar5.serializer());
            }
        }
        if (Intrinsics.e(dVar, c.f65369d)) {
            b bVar2 = (b) this;
            try {
                bVar2.b.i(bVar2.f65366c, groupCartId);
                String str6 = cVar.b;
                com.swiggy.lynx.model.response.a aVar6 = com.swiggy.lynx.model.response.a.INSTANCE;
                com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str6, null, aVar6, aVar6.serializer(), 6);
            } catch (Exception e4) {
                w.l("GroupCartPlugin", e4);
                String str7 = cVar.b;
                com.swiggy.lynx.model.response.a aVar7 = com.swiggy.lynx.model.response.a.INSTANCE;
                swiggyLynxWebView.a(str7, 1, "Failed to process group cart request", aVar7, aVar7.serializer());
            }
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    default void b(Intent intent) {
        intent.getClass();
    }

    @Override // com.swiggy.lynx.plugin.a
    default void c() {
    }

    @Override // com.swiggy.lynx.plugin.a
    default boolean d(com.swiggy.lynx.webinterface.c cVar) {
        cVar.getClass();
        return false;
    }

    @Override // com.swiggy.lynx.plugin.a
    default void onActivityResult(int i2, int i3, Intent intent) {
    }
}
