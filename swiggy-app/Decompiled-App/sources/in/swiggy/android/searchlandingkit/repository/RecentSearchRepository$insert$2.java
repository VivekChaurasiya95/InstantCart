package in.swiggy.android.searchlandingkit.repository;

import com.google.mlkit.vision.common.InputImage;
import defpackage.e;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.searchlandingkit.repository.RecentSearchRepository$insert$2", f = "RecentSearchRepository.kt", l = {InputImage.IMAGE_FORMAT_YUV_420_888}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RecentSearchRepository$insert$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63808a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f63809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f63810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f63811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f63812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f63813g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentSearchRepository$insert$2(String str, String str2, String str3, String str4, String str5, a aVar, d dVar) {
        super(2, dVar);
        this.b = str;
        this.f63809c = str2;
        this.f63810d = str3;
        this.f63811e = str4;
        this.f63812f = str5;
        this.f63813g = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new RecentSearchRepository$insert$2(this.b, this.f63809c, this.f63810d, this.f63811e, this.f63812f, this.f63813g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RecentSearchRepository$insert$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63808a;
        if (i2 == 0) {
            l.b(obj);
            Date time = Calendar.getInstance().getTime();
            time.getClass();
            String str = this.f63812f;
            if (str == null) {
                str = "";
            }
            in.swiggy.android.searchlandingkit.db.d dVar = new in.swiggy.android.searchlandingkit.db.d(null, this.b, this.f63809c, this.f63810d, this.f63811e, time, str);
            in.swiggy.android.searchlandingkit.db.a aVar = this.f63813g.f63814a;
            this.f63808a = 1;
            Object objF = androidx.room.util.a.f(aVar.f63785a, this, new in.swiggy.android.orderdetails.viewmodel.account.c(10, aVar, dVar), false, true);
            if (objF != obj2) {
                objF = Unit.f87273a;
            }
            if (objF == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
