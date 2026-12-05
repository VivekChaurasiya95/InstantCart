package in.swiggy.android.dosplitbill.utils;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Build;
import android.provider.ContactsContract;
import com.facebook.appevents.c;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import in.swiggy.android.dosplitbill.data.model.Contact;
import in.swiggy.android.widget.list.unserviceable.restaurant.di.b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.k;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {
    public static void a(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        imageDecoder.getClass();
        imageInfo.getClass();
        source.getClass();
        imageDecoder.setAllocator(1);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:19:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    public static Bitmap b(ContentResolver contentResolver, Contact contact) throws IOException {
        String str;
        InputStream inputStreamOpenInputStream;
        Object failure;
        Bitmap bitmapDecodeStream;
        Long l2 = contact.f47281e;
        Object obj = null;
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
        if (inputStreamOpenInputStream == null) {
            return null;
        }
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                try {
                    k kVar = Result.b;
                    ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(ByteBuffer.wrap(b.I(inputStreamOpenInputStream)));
                    sourceCreateSource.getClass();
                    failure = ImageDecoder.decodeBitmap(sourceCreateSource, new in.swiggy.address.formV2.utils.b(1));
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (!(failure instanceof Result.Failure)) {
                    obj = failure;
                }
                bitmapDecodeStream = (Bitmap) obj;
            } else {
                bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStreamOpenInputStream);
            }
            inputStreamOpenInputStream.close();
            return bitmapDecodeStream;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                c.j(inputStreamOpenInputStream, th2);
                throw th3;
            }
        }
    }

    public static Object c(Context context, Contact contact, int i2, d dVar) {
        e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new DoSplitBillUtils$loadAvatarBitmap$2(context, contact, i2, null), dVar);
    }
}
