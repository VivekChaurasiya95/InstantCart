package io.ktor.http.cio;

import androidx.compose.material.f1;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import io.ktor.utils.io.m;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.http.cio.HttpParserKt", f = "HttpParser.kt", l = {ModuleDescriptor.MODULE_VERSION}, m = "parseHeaders", v = 1)
@Metadata(k = 3, mv = {2, 3, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HttpParserKt$parseHeaders$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f86134a;
    public io.ktor.http.cio.internals.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f1 f86135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f86136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f86137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f86138f;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f86137e = obj;
        this.f86138f |= Integer.MIN_VALUE;
        return f.c(null, null, null, this);
    }
}
