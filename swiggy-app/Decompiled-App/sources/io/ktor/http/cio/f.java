package io.ktor.http.cio;

import androidx.compose.material.f1;
import io.ktor.utils.io.u;
import java.util.List;
import java.util.Set;
import kotlin.collections.a0;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f86171a = x.U(new Character[]{Character.valueOf(IOUtils.DIR_SEPARATOR_UNIX), '?', '#', '@'});

    static {
        List list = u.b;
        List listJ = a0.j("HTTP/1.0", "HTTP/1.1");
        listJ.getClass();
        in.swiggy.android.restaurantlistingpage.repeatitems.e.i(listJ, new io.ktor.client.b(5), new in.swiggy.dls.do_component_kit.offerwidget.v2.c((byte) 0, 7));
    }

    public static final void a(io.ktor.http.cio.internals.c cVar, char c2) {
        throw new ParserException("Character with code " + (c2 & 255) + " is not allowed in header names, \n" + ((Object) cVar));
    }

    public static final int b(io.ktor.http.cio.internals.c cVar, f1 f1Var) {
        int i2 = f1Var.f5574c;
        for (int i3 = f1Var.b; i3 < i2; i3++) {
            char cCharAt = cVar.charAt(i3);
            if (cCharAt == ':' && i3 != f1Var.b) {
                f1Var.b = i3 + 1;
                return i3;
            }
            if (Intrinsics.f(cCharAt, 32) <= 0 || StringsKt.L("\"(),/:;<=>?@[\\]{}", cCharAt)) {
                int i4 = f1Var.b;
                if (cCharAt == ':') {
                    throw new ParserException("Empty header names are not allowed as per RFC7230.");
                }
                if (i3 == i4) {
                    throw new ParserException("Multiline headers via line folding is not supported since it is deprecated as per RFC7230.");
                }
                a(cVar, cCharAt);
                throw null;
            }
        }
        throw new ParserException("No colon in HTTP header in " + cVar.subSequence(f1Var.b, f1Var.f5574c).toString() + " in builder: \n" + ((Object) cVar));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:25:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:29:0x007a A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:12:0x002e, B:27:0x006e, B:29:0x007a, B:31:0x007e, B:35:0x008b, B:38:0x0097, B:41:0x00a3, B:43:0x00a8, B:59:0x00d8, B:19:0x004d, B:23:0x0061, B:46:0x00b1, B:55:0x00c7, B:56:0x00ca, B:57:0x00cb, B:58:0x00d0, B:60:0x00e7, B:61:0x00ee, B:62:0x00ef, B:64:0x00f7), top: B:68:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:31:0x007e A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:12:0x002e, B:27:0x006e, B:29:0x007a, B:31:0x007e, B:35:0x008b, B:38:0x0097, B:41:0x00a3, B:43:0x00a8, B:59:0x00d8, B:19:0x004d, B:23:0x0061, B:46:0x00b1, B:55:0x00c7, B:56:0x00ca, B:57:0x00cb, B:58:0x00d0, B:60:0x00e7, B:61:0x00ee, B:62:0x00ef, B:64:0x00f7), top: B:68:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0087  */
    /* JADX WARN: Code duplicated, block: B:35:0x008b A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:12:0x002e, B:27:0x006e, B:29:0x007a, B:31:0x007e, B:35:0x008b, B:38:0x0097, B:41:0x00a3, B:43:0x00a8, B:59:0x00d8, B:19:0x004d, B:23:0x0061, B:46:0x00b1, B:55:0x00c7, B:56:0x00ca, B:57:0x00cb, B:58:0x00d0, B:60:0x00e7, B:61:0x00ee, B:62:0x00ef, B:64:0x00f7), top: B:68:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0097 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:12:0x002e, B:27:0x006e, B:29:0x007a, B:31:0x007e, B:35:0x008b, B:38:0x0097, B:41:0x00a3, B:43:0x00a8, B:59:0x00d8, B:19:0x004d, B:23:0x0061, B:46:0x00b1, B:55:0x00c7, B:56:0x00ca, B:57:0x00cb, B:58:0x00d0, B:60:0x00e7, B:61:0x00ee, B:62:0x00ef, B:64:0x00f7), top: B:68:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:12:0x002e, B:27:0x006e, B:29:0x007a, B:31:0x007e, B:35:0x008b, B:38:0x0097, B:41:0x00a3, B:43:0x00a8, B:59:0x00d8, B:19:0x004d, B:23:0x0061, B:46:0x00b1, B:55:0x00c7, B:56:0x00ca, B:57:0x00cb, B:58:0x00d0, B:60:0x00e7, B:61:0x00ee, B:62:0x00ef, B:64:0x00f7), top: B:68:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b1 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:12:0x002e, B:27:0x006e, B:29:0x007a, B:31:0x007e, B:35:0x008b, B:38:0x0097, B:41:0x00a3, B:43:0x00a8, B:59:0x00d8, B:19:0x004d, B:23:0x0061, B:46:0x00b1, B:55:0x00c7, B:56:0x00ca, B:57:0x00cb, B:58:0x00d0, B:60:0x00e7, B:61:0x00ee, B:62:0x00ef, B:64:0x00f7), top: B:68:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00a3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00c7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x006b -> B:27:0x006e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(io.ktor.utils.io.m r16, io.ktor.http.cio.internals.c r17, androidx.compose.material.f1 r18, kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.f.c(io.ktor.utils.io.m, io.ktor.http.cio.internals.c, androidx.compose.material.f1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void d(io.ktor.http.cio.internals.b bVar) {
        if (StringsKt.M(bVar, ":")) {
            throw new ParserException("Host header with ':' should contains port: " + ((Object) bVar));
        }
        for (int i2 = 0; i2 < bVar.length(); i2++) {
            Character chValueOf = Character.valueOf(bVar.charAt(i2));
            Set set = f86171a;
            if (set.contains(chValueOf)) {
                throw new ParserException("Host cannot contain any of the following symbols: " + set);
            }
        }
    }
}
