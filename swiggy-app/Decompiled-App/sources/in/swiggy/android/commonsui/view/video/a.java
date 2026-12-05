package in.swiggy.android.commonsui.view.video;

import android.view.View;
import androidx.compose.runtime.h1;
import in.swiggy.android.dls.haptics.Haptic;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32985a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f32986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f32987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f32988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f32989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f32990g;

    public /* synthetic */ a(View view, boolean z, ArrayList arrayList, c0 c0Var, Function0 function0, h1 h1Var) {
        this.f32985a = 3;
        this.b = view;
        this.f32988e = z;
        this.f32986c = arrayList;
        this.f32987d = c0Var;
        this.f32989f = function0;
        this.f32990g = h1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f32985a;
        Object obj = this.f32990g;
        Object obj2 = this.f32987d;
        Object obj3 = this.f32986c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                return ExoPlayerHandler.Companion.createObservable$lambda$0((ExoPlayerData) obj4, (ExoPlayerEventData) obj3, (IExoPlayerEventHandler) obj2, this.f32988e, this.f32989f, (Function0) obj);
            case 1:
                return ExoPlayerHandler.Companion.createLiveData$lambda$0((ExoPlayerData) obj4, (ExoPlayerEventData) obj3, (IExoPlayerEventHandler) obj2, this.f32988e, this.f32989f, (Function0) obj);
            case 2:
                return ExoPlayerHandler.Companion.create$lambda$0((ExoPlayerData) obj4, (ExoPlayerEventData) obj3, (IExoPlayerEventHandler) obj2, this.f32988e, this.f32989f, (Function0) obj);
            default:
                ArrayList arrayList = (ArrayList) obj3;
                c0 c0Var = (c0) obj2;
                h1 h1Var = (h1) obj;
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj4, Haptic.Weak);
                if (!this.f32988e) {
                    int i3 = 0;
                    for (Object obj5 : arrayList) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            a0.p();
                            throw null;
                        }
                        if (((in.swiggy.android.accounts.dataModel.d) obj5) instanceof in.swiggy.android.accounts.components.data.pastOrder.b) {
                            h1Var.setValue(Integer.valueOf(i3));
                        }
                        i3 = i4;
                    }
                    Boolean bool = Boolean.TRUE;
                    q0 q0Var = (q0) c0Var;
                    q0Var.getClass();
                    q0Var.l(null, bool);
                }
                this.f32989f.invoke();
                return Unit.f87273a;
        }
    }

    public /* synthetic */ a(ExoPlayerData exoPlayerData, ExoPlayerEventData exoPlayerEventData, IExoPlayerEventHandler iExoPlayerEventHandler, boolean z, Function0 function0, Function0 function1, int i2) {
        this.f32985a = i2;
        this.b = exoPlayerData;
        this.f32986c = exoPlayerEventData;
        this.f32987d = iExoPlayerEventHandler;
        this.f32988e = z;
        this.f32989f = function0;
        this.f32990g = function1;
    }
}
