package in.swiggy.android.commonsui.ui.view.fullscreenvideo;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.accounts.components.ui.header.c;
import in.swiggy.android.commonsui.view.video.ExoPlayerData;
import in.swiggy.android.commonsui.view.video.ExoPlayerHandler;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.ui.arch.navigation.a f32492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f32493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f32494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f32495g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f32496h;

    public b(in.swiggy.android.commonsui.ui.arch.navigation.a aVar, in.swiggy.android.dagger.exoplayer.a aVar2, a aVar3) {
        aVar.getClass();
        aVar3.getClass();
        this.f32492d = aVar;
        c cVar = new c(this, 25);
        this.f32493e = cVar;
        ExoPlayerHandler.Companion companion = ExoPlayerHandler.INSTANCE;
        ExoPlayerData exoPlayerData = aVar3.f32490a;
        this.f32494f = ExoPlayerHandler.Companion.createLiveData$default(companion, exoPlayerData, aVar3.b, aVar2, false, null, cVar, 16, null);
        this.f32495g = new MutableLiveData(Float.valueOf(aVar3.f32491c ? -1.0f : 1.6f));
        Boolean showCrossButton = exoPlayerData.getShowCrossButton();
        this.f32496h = new MutableLiveData(Boolean.valueOf(showCrossButton != null ? showCrossButton.booleanValue() : true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        ExoPlayerHandler exoPlayerHandler = (ExoPlayerHandler) R3().getValue();
        if (exoPlayerHandler != null) {
            exoPlayerHandler.onDisappeared();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        ExoPlayerHandler exoPlayerHandler = (ExoPlayerHandler) R3().getValue();
        if (exoPlayerHandler != null) {
            exoPlayerHandler.onAppeared();
        }
    }

    public final MutableLiveData R3() {
        return (MutableLiveData) this.f32494f.getF87262a();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        P3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        ExoPlayerHandler exoPlayerHandler = (ExoPlayerHandler) R3().getValue();
        if (exoPlayerHandler != null) {
            exoPlayerHandler.onDismiss();
        }
    }
}
