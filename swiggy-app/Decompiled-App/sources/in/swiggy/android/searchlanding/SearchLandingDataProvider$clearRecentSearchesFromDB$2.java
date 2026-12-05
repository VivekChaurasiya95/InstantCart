package in.swiggy.android.searchlanding;

import android.content.SharedPreferences;
import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.SearchLandingDataProvider$clearRecentSearchesFromDB$2", f = "SearchLandingDataProvider.kt", l = {MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchLandingDataProvider$clearRecentSearchesFromDB$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63599a;
    public final /* synthetic */ u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f63600c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLandingDataProvider$clearRecentSearchesFromDB$2(u uVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = uVar;
        this.f63600c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchLandingDataProvider$clearRecentSearchesFromDB$2(this.b, this.f63600c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLandingDataProvider$clearRecentSearchesFromDB$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63599a;
        u uVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.searchlandingkit.repository.a aVar = uVar.f63767m;
            if (aVar == null) {
                Intrinsics.l("repository");
                throw null;
            }
            this.f63599a = 1;
            if (aVar.a(this.f63600c, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        uVar.z.clear();
        SharedPreferences sharedPreferences = uVar.r;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("has_pre_search_clear_clicked", true);
        editorEdit.commit();
        return Unit.f87273a;
    }
}
