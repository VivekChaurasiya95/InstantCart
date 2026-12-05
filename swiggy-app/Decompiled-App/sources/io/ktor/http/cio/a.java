package io.ktor.http.cio;

import io.ktor.http.cio.internals.UnsupportedMediaTypeExceptionCIO;
import io.ktor.utils.io.m;
import java.io.IOException;
import kotlin.collections.u;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.x;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f86164a;

    /* JADX WARN: Code duplicated, block: B:14:0x0043  */
    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    public a(CoroutineContext coroutineContext, m mVar, String str, Long l2) throws IOException {
        char c2;
        coroutineContext.getClass();
        mVar.getClass();
        this.f86164a = coroutineContext;
        kotlinx.io.bytestring.a aVar = h.f86172a;
        io.ktor.http.e eVar = io.ktor.http.c.f86126a;
        boolean z = true;
        if (!StringsKt.g0(str, "multipart/", true)) {
            throw new UnsupportedMediaTypeExceptionCIO("Failed to parse multipart: Content-Type should be multipart/* but it is " + ((Object) str));
        }
        int length = str.length();
        int i2 = 0;
        char c3 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            }
            char cCharAt = str.charAt(i2);
            if (c3 != 0) {
                if (c3 == 1) {
                    if (cCharAt != '=') {
                        if (cCharAt != ';') {
                            if (cCharAt != ',') {
                                if (cCharAt != ' ') {
                                    if (i3 == 0 && StringsKt.f0(i2, str)) {
                                        break;
                                    } else {
                                        i3++;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                c3 = 0;
                            }
                        } else {
                            i3 = 0;
                        }
                    } else {
                        c3 = 2;
                    }
                } else if (c3 != 2) {
                    if (c3 != 3) {
                        if (c3 == 4) {
                            c3 = 3;
                        }
                    } else if (cCharAt == '\"') {
                        c3 = 1;
                        i3 = 0;
                    } else if (cCharAt == '\\') {
                        c3 = 4;
                    }
                } else if (cCharAt == '\"') {
                    c3 = 3;
                } else if (cCharAt == ',') {
                    c3 = 0;
                } else if (cCharAt == ';') {
                    c3 = 1;
                    i3 = 0;
                }
            } else if (cCharAt == ';') {
                c3 = 1;
                i3 = 0;
            }
            i2++;
        }
        if (i2 == -1) {
            kotlinx.io.a.B("Failed to parse multipart: Content-Type's boundary parameter is missing");
            throw null;
        }
        int i4 = i2 + 9;
        byte[] bArr = new byte[74];
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        h.c(ref$IntRef, bArr, (byte) 13);
        h.c(ref$IntRef, bArr, (byte) 10);
        h.c(ref$IntRef, bArr, (byte) 45);
        h.c(ref$IntRef, bArr, (byte) 45);
        int length2 = str.length();
        char c4 = 0;
        while (i4 < length2) {
            char cCharAt2 = str.charAt(i4);
            int i5 = cCharAt2 & 65535;
            if (i5 > 127) {
                String string = Integer.toString(i5, CharsKt.checkRadix(16));
                string.getClass();
                in.swiggy.android.widget.dish.compose.factory.d.f(string, "Failed to parse multipart: wrong boundary byte 0x", " - should be 7bit character");
                throw null;
            }
            if (c4 == 0) {
                c2 = ';';
                if (cCharAt2 == ' ') {
                    continue;
                } else if (cCharAt2 == '\"') {
                    c4 = 2;
                } else {
                    if (cCharAt2 == ',' || cCharAt2 == ';') {
                        break;
                    }
                    h.c(ref$IntRef, bArr, (byte) i5);
                    c4 = 1;
                }
                i4++;
                z = true;
            } else if (c4 == z) {
                if (cCharAt2 != ' ' && cCharAt2 != ',') {
                    c2 = ';';
                    if (cCharAt2 == ';') {
                        break;
                    }
                    h.c(ref$IntRef, bArr, (byte) i5);
                    i4++;
                    z = true;
                } else {
                    break;
                }
            } else {
                if (c4 == 2) {
                    if (cCharAt2 == '\"') {
                        break;
                    } else if (cCharAt2 != '\\') {
                        h.c(ref$IntRef, bArr, (byte) i5);
                    } else {
                        c4 = 3;
                    }
                } else if (c4 == 3) {
                    h.c(ref$IntRef, bArr, (byte) i5);
                    c4 = 2;
                }
                c2 = ';';
                i4++;
                z = true;
            }
        }
        int i6 = ref$IntRef.f87427a;
        if (i6 == 4) {
            kotlinx.io.a.B("Empty multipart boundary is not allowed");
            throw null;
        }
        MultipartKt$parseMultipart$1 multipartKt$parseMultipart$1 = new MultipartKt$parseMultipart$1(mVar, new kotlinx.io.bytestring.a(u.j(0, bArr, i6), 0), l2, null);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f87364a;
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        kotlinx.coroutines.channels.m mVar2 = new kotlinx.coroutines.channels.m(x.b(this, emptyCoroutineContext), l.a(0, 4, bufferOverflow));
        coroutineStart.invoke(multipartKt$parseMultipart$1, mVar2, mVar2);
    }

    @Override // kotlinx.coroutines.d0
    public final CoroutineContext getCoroutineContext() {
        return this.f86164a;
    }
}
