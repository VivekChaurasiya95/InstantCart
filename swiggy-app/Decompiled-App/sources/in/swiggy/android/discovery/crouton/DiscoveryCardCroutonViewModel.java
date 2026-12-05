package in.swiggy.android.discovery.crouton;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import defpackage.e;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.analytics.interfaces.a;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mndutils.crouton.c;
import in.swiggy.android.mndutils.crouton.f;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.v;
import in.swiggy.android.widget.commons.d;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.serialization.json.r;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 M2\u00020\u0001:\u0001MBW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0013J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001e\u0010\u0013J\u000f\u0010\u001f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001f\u0010\u0013J\u000f\u0010 \u001a\u00020\nH\u0007¢\u0006\u0004\b \u0010\u0013J\u000f\u0010!\u001a\u00020\nH\u0007¢\u0006\u0004\b!\u0010\u0013J\u000f\u0010\"\u001a\u00020\nH\u0007¢\u0006\u0004\b\"\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010'R\"\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010(R\u0017\u0010)\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010.\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020\u0006028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u00107\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b7\u0010/\u001a\u0004\b8\u00101R\u0017\u00109\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b9\u0010/\u001a\u0004\b:\u00101R(\u0010;\u001a\u00020\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b;\u0010<\u0012\u0004\b@\u0010\u0013\u001a\u0004\b=\u0010\u001c\"\u0004\b>\u0010?R$\u0010B\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0017\u0010H\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bH\u0010*\u001a\u0004\bI\u0010,R\"\u0010J\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010*\u001a\u0004\bK\u0010,\"\u0004\bL\u0010\u0017¨\u0006N"}, d2 = {"Lin/swiggy/android/discovery/crouton/DiscoveryCardCroutonViewModel;", "Lin/swiggy/android/widget/commons/d;", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lin/swiggy/android/analytics/interfaces/a;", "eventHandler", "", "screenName", "Lkotlin/Function1;", "", "", "scrollToPosition", "Lkotlinx/coroutines/d0;", "coroutineScope", "", "extraData", "<init>", "(Landroid/content/SharedPreferences;Lin/swiggy/android/analytics/interfaces/a;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/d0;Ljava/util/Map;)V", "playLottieAnimationAfterDelay", "()V", "getFtueConfig", "position", "showCroutonWithAnimation", "(I)V", "removeCrouton", "removeCroutonOnScrolled", "", "shouldShowCrouton", "()Z", "isValidConfig", "disableCrounton", "sendImpressionEvent", "sendClickEvent", "onClick", "onCloseCroutonClick", "Landroid/content/SharedPreferences;", "Lin/swiggy/android/analytics/interfaces/a;", "Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;", "Lkotlinx/coroutines/d0;", "Ljava/util/Map;", "lottieAsset", "I", "getLottieAsset", "()I", "Landroidx/databinding/ObservableBoolean;", "showCrouton", "Landroidx/databinding/ObservableBoolean;", "getShowCrouton", "()Landroidx/databinding/ObservableBoolean;", "Landroidx/databinding/ObservableField;", EntityTileTextContainer.TITLE, "Landroidx/databinding/ObservableField;", "getTitle", "()Landroidx/databinding/ObservableField;", "startAnimation", "getStartAnimation", "showLottieAnimation", "getShowLottieAnimation", "showCroutonForSession", "Z", "getShowCroutonForSession", "setShowCroutonForSession", "(Z)V", "getShowCroutonForSession$annotations", "Lin/swiggy/android/mndutils/crouton/c;", "ftueConfiguration", "Lin/swiggy/android/mndutils/crouton/c;", "getFtueConfiguration", "()Lin/swiggy/android/mndutils/crouton/c;", "setFtueConfiguration", "(Lin/swiggy/android/mndutils/crouton/c;)V", "discoveryCroutonShowCount", "getDiscoveryCroutonShowCount", "discoveryCardPosition", "getDiscoveryCardPosition", "setDiscoveryCardPosition", "Companion", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DiscoveryCardCroutonViewModel extends d {

    @NotNull
    private static final String DISCOVERY_CARD_CROUTON_SHOW_COUNT = "discovery_card_crouton_count";
    private static final long LOTTIE_ANIMATION_DELAY = 1000;

    @NotNull
    public static final String TAG = "DiscoveryCardCroutonViewModel";
    private final d0 coroutineScope;
    private int discoveryCardPosition;
    private final int discoveryCroutonShowCount;

    @NotNull
    private final a eventHandler;
    private final Map<String, String> extraData;
    private c ftueConfiguration;
    private final int lottieAsset;

    @NotNull
    private final String screenName;

    @NotNull
    private final Function1<Integer, Unit> scrollToPosition;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final ObservableBoolean showCrouton;
    private boolean showCroutonForSession;

    @NotNull
    private final ObservableBoolean showLottieAnimation;

    @NotNull
    private final ObservableBoolean startAnimation;

    @NotNull
    private final ObservableField<String> title;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.crouton.DiscoveryCardCroutonViewModel$playLottieAnimationAfterDelay$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.crouton.DiscoveryCardCroutonViewModel$playLottieAnimationAfterDelay$1", f = "DiscoveryCardCroutonViewModel.kt", l = {79}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(kotlin.coroutines.d<? super AnonymousClass1> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d<Unit> create(Object obj, kotlin.coroutines.d<?> dVar) {
            AnonymousClass1 anonymousClass1 = DiscoveryCardCroutonViewModel.this.new AnonymousClass1(dVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(d0 d0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((AnonymousClass1) create(d0Var, dVar)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            d0 d0Var = (d0) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.label;
            try {
                if (i2 == 0) {
                    l.b(obj);
                    n.o(d0Var);
                    this.L$0 = d0Var;
                    this.label = 1;
                    if (n.l(1000L, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                n.o(d0Var);
                DiscoveryCardCroutonViewModel.this.getShowLottieAnimation().f(true);
            } catch (CancellationException e2) {
                w.l(DiscoveryCardCroutonViewModel.TAG, e2);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DiscoveryCardCroutonViewModel(@NotNull SharedPreferences sharedPreferences, @NotNull a aVar, @NotNull String str, @NotNull Function1<? super Integer, Unit> function1, d0 d0Var, Map<String, String> map) {
        sharedPreferences.getClass();
        aVar.getClass();
        str.getClass();
        function1.getClass();
        this.sharedPreferences = sharedPreferences;
        this.eventHandler = aVar;
        this.screenName = str;
        this.scrollToPosition = function1;
        this.coroutineScope = d0Var;
        this.extraData = map;
        this.lottieAsset = v.ftue_lottie;
        this.showCrouton = new ObservableBoolean(false);
        this.title = new ObservableField<>("");
        this.startAnimation = new ObservableBoolean(false);
        this.showLottieAnimation = new ObservableBoolean(false);
        this.discoveryCroutonShowCount = sharedPreferences.getInt(DISCOVERY_CARD_CROUTON_SHOW_COUNT, 0);
        this.discoveryCardPosition = -1;
    }

    public static /* synthetic */ void getShowCroutonForSession$annotations() {
    }

    private final void playLottieAnimationAfterDelay() {
        d0 d0Var = this.coroutineScope;
        if (d0Var != null) {
            n.w(d0Var, null, null, new AnonymousClass1(null), 3);
        }
    }

    public final void disableCrounton() {
        f fVar;
        Integer num;
        this.showCroutonForSession = true;
        removeCrouton();
        SharedPreferences sharedPreferences = this.sharedPreferences;
        c cVar = this.ftueConfiguration;
        com.facebook.appevents.internal.e.P(sharedPreferences, DISCOVERY_CARD_CROUTON_SHOW_COUNT, Integer.valueOf((cVar == null || (fVar = cVar.f57089a) == null || (num = fVar.b) == null) ? this.discoveryCroutonShowCount : num.intValue()));
    }

    public final int getDiscoveryCardPosition() {
        return this.discoveryCardPosition;
    }

    public final int getDiscoveryCroutonShowCount() {
        return this.discoveryCroutonShowCount;
    }

    public final void getFtueConfig() {
        String string = this.sharedPreferences.getString("ftue_configuration", "");
        if (string == null || StringsKt.T(string)) {
            return;
        }
        r rVar = t.f32023a;
        Object objB = null;
        if (!StringsKt.T(string)) {
            try {
                r rVar2 = t.f32023a;
                rVar2.getClass();
                objB = rVar2.b(string, c.Companion.serializer());
            } catch (Throwable th) {
                w.l(t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
            }
        }
        c cVar = (c) objB;
        if (cVar == null) {
            cVar = new c();
        }
        this.ftueConfiguration = cVar;
    }

    public final c getFtueConfiguration() {
        return this.ftueConfiguration;
    }

    public final int getLottieAsset() {
        return this.lottieAsset;
    }

    @NotNull
    public final ObservableBoolean getShowCrouton() {
        return this.showCrouton;
    }

    public final boolean getShowCroutonForSession() {
        return this.showCroutonForSession;
    }

    @NotNull
    public final ObservableBoolean getShowLottieAnimation() {
        return this.showLottieAnimation;
    }

    @NotNull
    public final ObservableBoolean getStartAnimation() {
        return this.startAnimation;
    }

    @NotNull
    public final ObservableField<String> getTitle() {
        return this.title;
    }

    public final boolean isValidConfig() {
        f fVar;
        f fVar2;
        Integer num;
        f fVar3;
        c cVar = this.ftueConfiguration;
        if ((cVar == null || (fVar3 = cVar.f57089a) == null) ? false : fVar3.f57091a) {
            if (((cVar == null || (fVar2 = cVar.f57089a) == null || (num = fVar2.b) == null) ? 0 : num.intValue()) > 0) {
                c cVar2 = this.ftueConfiguration;
                String str = (cVar2 == null || (fVar = cVar2.f57089a) == null) ? null : fVar.f57092c;
                if (!(str == null || StringsKt.T(str))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void onClick() {
        this.scrollToPosition.invoke(Integer.valueOf(this.discoveryCardPosition));
        disableCrounton();
        sendClickEvent();
    }

    public final void onCloseCroutonClick() {
        disableCrounton();
    }

    public final void removeCrouton() {
        this.showCrouton.f(false);
        this.startAnimation.f(false);
        this.showLottieAnimation.f(false);
    }

    public final void removeCroutonOnScrolled(int position) {
        if (position > this.discoveryCardPosition) {
            disableCrounton();
        }
    }

    public final void sendClickEvent() {
        this.eventHandler.d(this.eventHandler.s(this.screenName, "click-discovery-crouton", "-", 9999, "-", this.extraData));
    }

    public final void sendImpressionEvent() {
        this.eventHandler.a(this.eventHandler.s(this.screenName, "impression-discovery-crouton", "-", 9999, "-", this.extraData));
    }

    public final void setDiscoveryCardPosition(int i2) {
        this.discoveryCardPosition = i2;
    }

    public final void setFtueConfiguration(c cVar) {
        this.ftueConfiguration = cVar;
    }

    public final void setShowCroutonForSession(boolean z) {
        this.showCroutonForSession = z;
    }

    public final boolean shouldShowCrouton() {
        f fVar;
        Integer num;
        if (isValidConfig() && !this.showCroutonForSession) {
            int i2 = this.discoveryCroutonShowCount;
            c cVar = this.ftueConfiguration;
            if (i2 < ((cVar == null || (fVar = cVar.f57089a) == null || (num = fVar.b) == null) ? 0 : num.intValue())) {
                return true;
            }
        }
        return false;
    }

    public final void showCroutonWithAnimation(int position) {
        String str;
        f fVar;
        if (this.showCrouton.b || position <= 0) {
            return;
        }
        this.discoveryCardPosition = position;
        getFtueConfig();
        if (shouldShowCrouton()) {
            ObservableField<String> observableField = this.title;
            c cVar = this.ftueConfiguration;
            if (cVar == null || (fVar = cVar.f57089a) == null || (str = fVar.f57092c) == null) {
                str = "";
            }
            observableField.f(str);
            this.showCrouton.f(true);
            this.startAnimation.f(true);
            com.facebook.appevents.internal.e.P(this.sharedPreferences, DISCOVERY_CARD_CROUTON_SHOW_COUNT, Integer.valueOf(this.discoveryCroutonShowCount + 1));
            sendImpressionEvent();
            playLottieAnimationAfterDelay();
        }
    }

    public /* synthetic */ DiscoveryCardCroutonViewModel(SharedPreferences sharedPreferences, a aVar, String str, Function1 function1, d0 d0Var, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(sharedPreferences, aVar, str, function1, (i2 & 16) != 0 ? null : d0Var, (i2 & 32) != 0 ? null : map);
    }
}
