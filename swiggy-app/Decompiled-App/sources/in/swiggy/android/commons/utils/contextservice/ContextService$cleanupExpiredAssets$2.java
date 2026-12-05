package in.swiggy.android.commons.utils.contextservice;

import in.swiggy.android.commons.utils.w;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commons.utils.contextservice.ContextService$cleanupExpiredAssets$2", f = "ContextService.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ContextService$cleanupExpiredAssets$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f31946a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextService$cleanupExpiredAssets$2(b bVar, d dVar) {
        super(2, dVar);
        this.f31946a = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new ContextService$cleanupExpiredAssets$2(this.f31946a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ContextService$cleanupExpiredAssets$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        File file = new File(this.f31946a.f31949a.getFilesDir(), "images");
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            name.getClass();
            if (x.p(name, ".png", false)) {
                String name2 = file2.getName();
                name2.getClass();
                File file3 = new File(file, StringsKt.p0(name2, CLConstants.DOT_SALT_DELIMETER).concat(".meta"));
                if (file3.exists()) {
                    try {
                        ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(file3));
                        try {
                            if (objectInputStream.readLong() < System.currentTimeMillis()) {
                                file2.delete();
                                file3.delete();
                            }
                            objectInputStream.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                com.facebook.appevents.c.j(objectInputStream, th);
                                throw th2;
                            }
                        }
                    } catch (IOException e2) {
                        w.l("b", e2);
                    }
                } else {
                    continue;
                }
            }
        }
        return Unit.f87273a;
    }
}
