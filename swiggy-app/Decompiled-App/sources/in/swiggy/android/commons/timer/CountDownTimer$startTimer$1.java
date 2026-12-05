package in.swiggy.android.commons.timer;

import com.payu.threeDS2.constants.PayU3DS2Constants;
import defpackage.e;
import in.swiggy.android.commons.utils.p;
import j$.util.DesugarTimeZone;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes4.dex */
@c(c = "in.swiggy.android.commons.timer.CountDownTimer$startTimer$1", f = "CountDownTimer.kt", l = {68}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CountDownTimer$startTimer$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31919a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f31920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f31921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f31922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f31923f;

    /* JADX INFO: renamed from: in.swiggy.android.commons.timer.CountDownTimer$startTimer$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.commons.timer.CountDownTimer$startTimer$1$1", f = "CountDownTimer.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f31924a;
        public final /* synthetic */ long b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f31925c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f31926d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f31927e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function1 function1, long j2, long j3, long j4, long j5, d dVar) {
            super(2, dVar);
            this.f31924a = function1;
            this.b = j2;
            this.f31925c = j3;
            this.f31926d = j4;
            this.f31927e = j5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.f31924a, this.b, this.f31925c, this.f31926d, this.f31927e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            this.f31924a.invoke(new b(this.b, this.f31925c, this.f31926d, this.f31927e));
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimer$startTimer$1(String str, a aVar, Function1 function1, d dVar) {
        super(2, dVar);
        this.f31921d = str;
        this.f31922e = aVar;
        this.f31923f = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        CountDownTimer$startTimer$1 countDownTimer$startTimer$1 = new CountDownTimer$startTimer$1(this.f31921d, this.f31922e, this.f31923f, dVar);
        countDownTimer$startTimer$1.f31920c = obj;
        return countDownTimer$startTimer$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CountDownTimer$startTimer$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ParseException {
        int i2;
        d0 d0Var = (d0) this.f31920c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.b;
        if (i3 == 0) {
            l.b(obj);
            i2 = 0;
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.f31919a;
            l.b(obj);
        }
        while (n.u(d0Var) && i2 == 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(PayU3DS2Constants.DD_MM_YY_HH_MM_SS_DATE_FORMAT, Locale.getDefault());
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone(in.swiggy.android.tejas.utils.d.TIME_ZONE_ASIA_KOLKATA));
            Date date = simpleDateFormat.parse(this.f31921d);
            long time = (date != null ? date.getTime() : 0L) - Calendar.getInstance(DesugarTimeZone.getTimeZone(in.swiggy.android.tejas.utils.d.TIME_ZONE_ASIA_KOLKATA)).getTime().getTime();
            long j2 = time / 86400000;
            long j3 = (time / 3600000) % 24;
            long j4 = (time / 60000) % 60;
            long j5 = (time / 1000) % 60;
            a aVar = this.f31922e;
            u1 u1Var = aVar.f31930d;
            if (u1Var != null) {
                p.c(u1Var);
            }
            aVar.f31930d = n.w((d0) aVar.f31929c.getF87262a(), null, null, new AnonymousClass1(this.f31923f, j2, j3, j4, j5, null), 3);
            if (j2 <= 0 && j3 <= 0 && j4 <= 0 && j5 <= 0) {
                i2 = 1;
            }
            this.f31920c = d0Var;
            this.f31919a = i2;
            this.b = 1;
            if (n.l(1000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
    }
}
