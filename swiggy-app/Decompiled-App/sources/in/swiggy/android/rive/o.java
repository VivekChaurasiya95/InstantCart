package in.swiggy.android.rive;

import android.net.Uri;
import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.controllers.RiveFileController;
import app.rive.runtime.kotlin.core.Artboard;
import app.rive.runtime.kotlin.core.File;
import app.rive.runtime.kotlin.core.FileAssetLoader;
import app.rive.runtime.kotlin.core.StateMachineInstance;
import app.rive.runtime.kotlin.core.ViewModelInstance;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.builders.SetBuilder;
import kotlin.collections.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public abstract class o {
    public static void a(RiveAnimationView riveAnimationView, ViewModelInstance viewModelInstance, j jVar, d0 d0Var) {
        ViewModelInstance viewModelInstance2;
        ViewModelInstance viewModelInstance3;
        riveAnimationView.getClass();
        d0Var.getClass();
        if (viewModelInstance != null) {
            RiveFileController controller = riveAnimationView.getController();
            List<StateMachineInstance> stateMachines = controller.getStateMachines();
            if (stateMachines.isEmpty()) {
                Artboard activeArtboard = controller.getActiveArtboard();
                if (activeArtboard == null) {
                    activeArtboard = null;
                }
                if (activeArtboard != null) {
                    activeArtboard.setViewModelInstance(viewModelInstance);
                }
            } else {
                Iterator<T> it = stateMachines.iterator();
                while (it.hasNext()) {
                    ((StateMachineInstance) it.next()).setViewModelInstance(viewModelInstance);
                }
            }
        }
        if (jVar == null) {
            return;
        }
        Iterator<T> it2 = riveAnimationView.getController().getStateMachines().iterator();
        do {
            if (!it2.hasNext()) {
                viewModelInstance2 = null;
                break;
            }
            viewModelInstance2 = ((StateMachineInstance) it2.next()).getViewModelInstance();
        } while (viewModelInstance2 == null);
        if (viewModelInstance2 != null) {
            viewModelInstance = viewModelInstance2;
        } else {
            Artboard activeArtboard2 = riveAnimationView.getController().getActiveArtboard();
            if (activeArtboard2 == null) {
                activeArtboard2 = null;
            }
            if (activeArtboard2 != null && (viewModelInstance3 = activeArtboard2.getViewModelInstance()) != null) {
                viewModelInstance = viewModelInstance3;
            }
        }
        if (viewModelInstance == null) {
            return;
        }
        u1 u1Var = jVar.f62924d;
        if (u1Var != null) {
            u1Var.e(null);
        }
        SetBuilder setBuilder = new SetBuilder();
        setBuilder.add("click");
        setBuilder.add("tap");
        setBuilder.addAll(jVar.f62923c.keySet());
        jVar.f62924d = kotlinx.coroutines.n.w(d0Var, null, null, new RiveBackgroundEventHandler$startVmiPropertyListeners$1(x0.a(setBuilder), viewModelInstance, jVar, null), 3);
    }

    public static in.swiggy.android.tejas.feature.home.grid.model.remoterive.a b(RemoteLottieEntity remoteLottieEntity) {
        k kVarC = c(remoteLottieEntity.getData().getLottieUrl());
        return new in.swiggy.android.tejas.feature.home.grid.model.remoterive.a(new in.swiggy.android.tejas.feature.home.grid.model.remoterive.b(remoteLottieEntity.getData().getId(), kVarC.f62930f, kVarC.f62928d, kVarC.f62926a, kVarC.f62927c, kVarC.b, remoteLottieEntity.getData().getCtaAction(), remoteLottieEntity.getData().getAnalytics(), remoteLottieEntity.getData().getEntityType(), remoteLottieEntity.getData().isFrequencyCappingEnabled(), remoteLottieEntity.getData().getThumbnail(), remoteLottieEntity.getData().getAccessibility(), remoteLottieEntity.getData().getFrequencyCapping(), remoteLottieEntity.getData().getFallbackImage(), remoteLottieEntity.getData().getThirdPartyAdsTracker(), remoteLottieEntity.getData().getDynamicInfoV2(), kVarC.f62929e, remoteLottieEntity.getData().getShouldShowThumbnail(), remoteLottieEntity.getData().getRiveEventActions()), remoteLottieEntity.getWidgetId());
    }

    public static k c(String str) {
        String strSubstring;
        str.getClass();
        String strF = f(str, "animation");
        String strF2 = f(str, "artboard");
        String strF3 = f(str, "stateMachine");
        String strF4 = f(str, "loopMode");
        String strF5 = f(str, "autoBind");
        try {
            Uri uri = Uri.parse(str);
            strSubstring = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).build().toString();
        } catch (Exception unused) {
            int iR = StringsKt.R(str, "?", 0, false, 6);
            strSubstring = iR == -1 ? str : str.substring(0, iR);
        }
        return new k(strF, strF2, strF3, strF4, strF5, strSubstring == null ? str : strSubstring);
    }

    public static boolean d(String str) {
        String path;
        if (str != null) {
            try {
                Uri uri = Uri.parse(str);
                if (uri != null && (path = uri.getPath()) != null && x.p(path, ".riv", false)) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static void e(p pVar) {
        HashMap mapP = androidx.compose.ui.unit.a.p("isSuccess", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        mapP.put("asset", pVar.f62953l);
        pVar.f62952k.a("rive_render", mapP);
    }

    public static String f(String str, String str2) {
        try {
            return Uri.parse(str).getQueryParameter(str2);
        } catch (Exception unused) {
            int iR = StringsKt.R(str, "?", 0, false, 6);
            if (iR == -1) {
                return null;
            }
            Iterator it = StringsKt__StringsKt.split$default(str.substring(iR + 1), new String[]{"&"}, false, 0, 6, null).iterator();
            while (it.hasNext()) {
                List listSplit$default = StringsKt__StringsKt.split$default((String) it.next(), new String[]{"="}, false, 0, 6, null);
                if (listSplit$default.size() == 2) {
                    String str3 = (String) listSplit$default.get(0);
                    String str4 = (String) listSplit$default.get(1);
                    if (Intrinsics.e(str3, str2)) {
                        return str4;
                    }
                }
            }
            return null;
        }
    }

    public static void g(RiveAnimationView riveAnimationView) {
        riveAnimationView.getClass();
        Object tag = riveAnimationView.getTag(f.rive_gyroscope_helper_tag);
        n nVar = tag instanceof n ? (n) tag : null;
        if (nVar != null) {
            nVar.c();
        }
        riveAnimationView.setTag(f.rive_gyroscope_helper_tag, null);
        riveAnimationView.getRendererAttributes().setResource(null);
        File file = riveAnimationView.getController().getFile();
        if (file != null && file.getRefs().get() > 0) {
            riveAnimationView.getController().setFile(null);
        }
        riveAnimationView.reset();
        FileAssetLoader assetLoader = riveAnimationView.getRendererAttributes().getAssetLoader();
        if (assetLoader == null || assetLoader.getRefs().get() <= 0) {
            riveAnimationView.getRendererAttributes().setAssetLoader(null);
        } else {
            riveAnimationView.setAssetLoader(null);
        }
    }
}
