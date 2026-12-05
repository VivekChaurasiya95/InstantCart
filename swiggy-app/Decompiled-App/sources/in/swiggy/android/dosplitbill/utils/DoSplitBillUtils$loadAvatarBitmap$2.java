package in.swiggy.android.dosplitbill.utils;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.ContactsContract;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import in.swiggy.android.dosplitbill.data.model.Contact;
import in.swiggy.android.widget.list.unserviceable.restaurant.di.b;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.dosplitbill.utils.DoSplitBillUtils$loadAvatarBitmap$2", f = "DoSplitBillUtils.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 2, 0})
@Instrumented
final class DoSplitBillUtils$loadAvatarBitmap$2 extends SuspendLambda implements Function2<d0, d<? super Bitmap>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47355a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Contact f47356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f47357d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoSplitBillUtils$loadAvatarBitmap$2(Context context, Contact contact, int i2, d dVar) {
        super(2, dVar);
        this.b = context;
        this.f47356c = contact;
        this.f47357d = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        DoSplitBillUtils$loadAvatarBitmap$2 doSplitBillUtils$loadAvatarBitmap$2 = new DoSplitBillUtils$loadAvatarBitmap$2(this.b, this.f47356c, this.f47357d, dVar);
        doSplitBillUtils$loadAvatarBitmap$2.f47355a = obj;
        return doSplitBillUtils$loadAvatarBitmap$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoSplitBillUtils$loadAvatarBitmap$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003e A[Catch: all -> 0x009b, TryCatch #0 {all -> 0x009b, blocks: (B:3:0x000e, B:5:0x001c, B:10:0x002a, B:25:0x005c, B:28:0x0064, B:30:0x0074, B:33:0x0079, B:34:0x0082, B:37:0x0088, B:39:0x008c, B:40:0x008f, B:47:0x00a0, B:48:0x00a3, B:13:0x003e, B:15:0x0042, B:20:0x004c, B:24:0x0058, B:45:0x009e), top: B:55:0x000e, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0042 A[Catch: all -> 0x009b, TryCatch #0 {all -> 0x009b, blocks: (B:3:0x000e, B:5:0x001c, B:10:0x002a, B:25:0x005c, B:28:0x0064, B:30:0x0074, B:33:0x0079, B:34:0x0082, B:37:0x0088, B:39:0x008c, B:40:0x008f, B:47:0x00a0, B:48:0x00a3, B:13:0x003e, B:15:0x0042, B:20:0x004c, B:24:0x0058, B:45:0x009e), top: B:55:0x000e, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:20:0x004c A[Catch: all -> 0x009b, TRY_LEAVE, TryCatch #0 {all -> 0x009b, blocks: (B:3:0x000e, B:5:0x001c, B:10:0x002a, B:25:0x005c, B:28:0x0064, B:30:0x0074, B:33:0x0079, B:34:0x0082, B:37:0x0088, B:39:0x008c, B:40:0x008f, B:47:0x00a0, B:48:0x00a3, B:13:0x003e, B:15:0x0042, B:20:0x004c, B:24:0x0058, B:45:0x009e), top: B:55:0x000e, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        String str;
        InputStream inputStreamOpenInputStream;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        Context context = this.b;
        Contact contact = this.f47356c;
        try {
            k kVar = Result.b;
            ContentResolver contentResolver = context.getContentResolver();
            contentResolver.getClass();
            Long l2 = contact.f47281e;
            int i2 = 1;
            if (l2 == null) {
                str = contact.f47280d;
                if (str == null) {
                    inputStreamOpenInputStream = null;
                } else {
                    if (str.length() <= 0) {
                        str = null;
                    }
                    if (str != null) {
                        inputStreamOpenInputStream = contentResolver.openInputStream(Uri.parse(str));
                    } else {
                        inputStreamOpenInputStream = null;
                    }
                }
            } else {
                if (l2.longValue() <= 0) {
                    l2 = null;
                }
                if (l2 != null) {
                    Uri uriWithAppendedId = ContentUris.withAppendedId(ContactsContract.Contacts.CONTENT_URI, l2.longValue());
                    uriWithAppendedId.getClass();
                    inputStreamOpenInputStream = ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uriWithAppendedId, true);
                    if (inputStreamOpenInputStream == null) {
                        str = contact.f47280d;
                        if (str == null) {
                            inputStreamOpenInputStream = null;
                        } else {
                            if (str.length() <= 0) {
                                str = null;
                            }
                            if (str != null) {
                                inputStreamOpenInputStream = contentResolver.openInputStream(Uri.parse(str));
                            } else {
                                inputStreamOpenInputStream = null;
                            }
                        }
                    }
                } else {
                    str = contact.f47280d;
                    if (str == null) {
                        inputStreamOpenInputStream = null;
                    } else {
                        if (str.length() <= 0) {
                            str = null;
                        }
                        if (str != null) {
                            inputStreamOpenInputStream = contentResolver.openInputStream(Uri.parse(str));
                        } else {
                            inputStreamOpenInputStream = null;
                        }
                    }
                }
            }
            if (inputStreamOpenInputStream != null) {
                try {
                    byte[] bArrI = b.I(inputStreamOpenInputStream);
                    inputStreamOpenInputStream.close();
                    if (bArrI.length == 0) {
                        failure = null;
                    } else {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactoryInstrumentation.decodeByteArray(bArrI, 0, bArrI.length, options);
                        if (options.outWidth <= 0 || options.outHeight <= 0) {
                            failure = null;
                        } else {
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            int i3 = options.outWidth;
                            int i4 = options.outHeight;
                            while (true) {
                                i3 /= 2;
                                int i5 = this.f47357d;
                                if (i3 < i5 || (i4 = i4 / 2) < i5) {
                                    break;
                                }
                                i2 *= 2;
                            }
                            options2.inSampleSize = i2;
                            options2.inPreferredConfig = Bitmap.Config.RGB_565;
                            failure = BitmapFactoryInstrumentation.decodeByteArray(bArrI, 0, bArrI.length, options2);
                        }
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        com.facebook.appevents.c.j(inputStreamOpenInputStream, th);
                        throw th2;
                    }
                }
            } else {
                failure = null;
            }
        } catch (Throwable th3) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th3);
        }
        k kVar3 = Result.b;
        if (failure instanceof Result.Failure) {
            return null;
        }
        return failure;
    }
}
