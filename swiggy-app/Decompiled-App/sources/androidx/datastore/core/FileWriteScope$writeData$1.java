package androidx.datastore.core;

import com.google.mlkit.common.MlKitException;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.FileWriteScope", f = "FileStorage.kt", l = {MlKitException.CODE_SCANNER_CANCELLED}, m = "writeData")
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FileWriteScope$writeData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FileOutputStream f10275a;
    public FileOutputStream b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f10276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f10277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10278e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileWriteScope$writeData$1(o oVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f10277d = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f10276c = obj;
        this.f10278e |= Integer.MIN_VALUE;
        return this.f10277d.d(null, this);
    }
}
