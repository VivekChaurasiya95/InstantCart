package androidx.exifinterface.media;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import androidx.camera.camera2.internal.l;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.common.MlKitException;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.w;
import j$.util.DesugarTimeZone;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final d W;
    public static final d[][] X;
    public static final d[] Y;
    public static final HashMap[] Z;
    public static final HashMap[] a0;
    public static final Set b0;
    public static final HashMap c0;
    public static final Charset d0;
    public static final byte[] e0;
    public static final byte[] f0;
    public static final Pattern g0;
    public static final Pattern h0;
    public static final Pattern i0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10633a;
    public final FileDescriptor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AssetManager.AssetInputStream f10634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap[] f10637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet f10638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ByteOrder f10639h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10640i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10641j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10642k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10643l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10644m;
    public byte[] n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public c t;
    public boolean u;
    public static final boolean v = Log.isLoggable("ExifInterface", 3);
    public static final List w = Arrays.asList(1, 6, 3, 8);
    public static final List x = Arrays.asList(2, 7, 4, 5);
    public static final int[] y = {8, 8, 8};
    public static final int[] z = {8};
    public static final byte[] A = {-1, -40, -1};
    public static final byte[] B = {102, 116, 121, 112};
    public static final byte[] C = {109, 105, 102, 49};
    public static final byte[] D = {104, 101, 105, 99};
    public static final byte[] E = {97, 118, 105, 102};
    public static final byte[] F = {97, 118, 105, 115};
    public static final byte[] G = {79, 76, 89, 77, 80, 0};
    public static final byte[] H = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final byte[] I = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final byte[] J = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
    public static final byte[] K = {82, 73, 70, 70};
    public static final byte[] L = {87, 69, 66, 80};
    public static final byte[] M = {69, 88, 73, 70};
    public static final byte[] N = {-99, 1, 42};
    public static final byte[] O = "VP8X".getBytes(Charset.defaultCharset());
    public static final byte[] P = "VP8L".getBytes(Charset.defaultCharset());
    public static final byte[] Q = "VP8 ".getBytes(Charset.defaultCharset());
    public static final byte[] R = "ANIM".getBytes(Charset.defaultCharset());
    public static final byte[] S = "ANMF".getBytes(Charset.defaultCharset());
    public static final String[] T = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    public static final int[] U = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    public static final byte[] V = {65, 83, 67, 73, 73, 0, 0, 0};

    static {
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ImageWidth", 256, 3, 4), new d("ImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962, 3, 4), new d("PixelYDimension", 40963, 3, 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5, 10), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5, 10), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ThumbnailImageWidth", 256, 3, 4), new d("ThumbnailImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        W = new d("StripOffsets", 273, 3);
        X = new d[][]{dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, new d[]{new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)}, new d[]{new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)}, new d[]{new d("AspectFrame", 4371, 3)}, new d[]{new d("ColorSpace", 55, 3)}};
        Y = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        Z = new HashMap[10];
        a0 = new HashMap[10];
        b0 = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        c0 = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        d0 = charsetForName;
        e0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        new SimpleDateFormat(PayU3DS2Constants.DD_MM_YY_HH_MM_SS_DATE_FORMAT, locale).setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        int i2 = 0;
        while (true) {
            d[][] dVarArr6 = X;
            if (i2 >= dVarArr6.length) {
                HashMap map = c0;
                d[] dVarArr7 = Y;
                map.put(Integer.valueOf(dVarArr7[0].f10629a), 5);
                map.put(Integer.valueOf(dVarArr7[1].f10629a), 1);
                map.put(Integer.valueOf(dVarArr7[2].f10629a), 2);
                map.put(Integer.valueOf(dVarArr7[3].f10629a), 3);
                map.put(Integer.valueOf(dVarArr7[4].f10629a), 7);
                map.put(Integer.valueOf(dVarArr7[5].f10629a), 8);
                Pattern.compile(".*[1-9].*");
                g0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                h0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                i0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            Z[i2] = new HashMap();
            a0[i2] = new HashMap();
            for (d dVar : dVarArr6[i2]) {
                Z[i2].put(Integer.valueOf(dVar.f10629a), dVar);
                a0[i2].put(dVar.b, dVar);
            }
            i2++;
        }
    }

    public g(String str) throws Throwable {
        boolean z2;
        d[][] dVarArr = X;
        this.f10637f = new HashMap[dVarArr.length];
        this.f10638g = new HashSet(dVarArr.length);
        this.f10639h = ByteOrder.BIG_ENDIAN;
        FileInputStream fileInputStream = null;
        if (str == null) {
            com.google.gson.internal.c.s("filename cannot be null");
            throw null;
        }
        this.f10634c = null;
        this.f10633a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                try {
                    Os.lseek(fileInputStream2.getFD(), 0L, OsConstants.SEEK_CUR);
                    z2 = true;
                } catch (Exception unused) {
                    if (v) {
                        Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                    }
                    z2 = false;
                }
                if (z2) {
                    this.b = fileInputStream2.getFD();
                } else {
                    this.b = null;
                }
                t(fileInputStream2);
                in.swiggy.android.foodcartcommons.services.c.j(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                in.swiggy.android.foodcartcommons.services.c.j(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static double b(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split(RemoteSettings.FORWARD_SLASH_STRING, -1);
            double d2 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split(RemoteSettings.FORWARD_SLASH_STRING, -1);
            double d3 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split(RemoteSettings.FORWARD_SLASH_STRING, -1);
            double d4 = ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d) + (d3 / 60.0d) + d2;
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d4;
            }
            return -d4;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException e2) {
            com.google.gson.internal.c.q(e2);
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
    }

    public static Pair q(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairQ = q(strArrSplit[0]);
            if (((Integer) pairQ.first).intValue() == 2) {
                return pairQ;
            }
            for (int i2 = 1; i2 < strArrSplit.length; i2++) {
                Pair pairQ2 = q(strArrSplit[i2]);
                int iIntValue = (((Integer) pairQ2.first).equals(pairQ.first) || ((Integer) pairQ2.second).equals(pairQ.first)) ? ((Integer) pairQ.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairQ.second).intValue() == -1 || !(((Integer) pairQ2.first).equals(pairQ.second) || ((Integer) pairQ2.second).equals(pairQ.second))) ? -1 : ((Integer) pairQ.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairQ = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairQ = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairQ;
        }
        if (!str.contains(RemoteSettings.FORWARD_SLASH_STRING)) {
            try {
                try {
                    long j2 = Long.parseLong(str);
                    if (j2 < 0 || j2 > 65535) {
                        return j2 < 0 ? new Pair(9, -1) : new Pair(4, -1);
                    }
                    return new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair(12, -1);
            }
        }
        String[] strArrSplit2 = str.split(RemoteSettings.FORWARD_SLASH_STRING, -1);
        if (strArrSplit2.length == 2) {
            try {
                long j3 = (long) Double.parseDouble(strArrSplit2[0]);
                long j4 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j3 >= 0 && j4 >= 0) {
                    if (j3 <= 2147483647L && j4 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    public static ByteOrder w(b bVar) throws IOException {
        short s = bVar.readShort();
        boolean z2 = v;
        if (s == 18761) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s != 19789) {
            kotlinx.io.a.r(Integer.toHexString(s), "Invalid byte order: ");
            return null;
        }
        if (z2) {
            Log.d("ExifInterface", "readExifSegment: Byte Align MM");
        }
        return ByteOrder.BIG_ENDIAN;
    }

    public final void A(int i2, String str, String str2) {
        HashMap[] mapArr = this.f10637f;
        if (mapArr[i2].isEmpty() || mapArr[i2].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i2];
        map.put(str2, (c) map.get(str));
        mapArr[i2].remove(str);
    }

    public final void B(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws IOException {
        byte b;
        byte[] bArr;
        if (v) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        b bVar = new b(bufferedInputStream);
        androidx.camera.core.impl.utils.c cVar = new androidx.camera.core.impl.utils.c(bufferedOutputStream, ByteOrder.BIG_ENDIAN);
        if (bVar.readByte() != -1) {
            kotlinx.io.a.B("Invalid marker");
            return;
        }
        cVar.d(-1);
        if (bVar.readByte() != -40) {
            kotlinx.io.a.B("Invalid marker");
            return;
        }
        cVar.d(-40);
        cVar.d(-1);
        cVar.d(-31);
        this.p = J(cVar);
        c cVar2 = this.t;
        byte[] bArr2 = f0;
        if (cVar2 != null) {
            cVar.write(-1);
            cVar.d(-31);
            cVar.r(bArr2.length + 2 + this.t.f10628d.length);
            cVar.write(bArr2);
            cVar.write(this.t.f10628d);
            this.u = true;
        }
        byte[] bArr3 = new byte[4096];
        while (bVar.readByte() == -1) {
            do {
                b = bVar.readByte();
            } while (b == -1);
            if (b == -39 || b == -38) {
                cVar.d(-1);
                cVar.d(b);
                in.swiggy.android.foodcartcommons.services.c.o(bVar, cVar);
                return;
            }
            if (b != -31) {
                cVar.d(-1);
                cVar.d(b);
                int unsignedShort = bVar.readUnsignedShort();
                cVar.r(unsignedShort);
                int i2 = unsignedShort - 2;
                if (i2 < 0) {
                    kotlinx.io.a.B("Invalid length");
                    return;
                }
                while (i2 > 0) {
                    int i3 = bVar.read(bArr3, 0, Math.min(i2, 4096));
                    if (i3 < 0) {
                        break;
                    }
                    cVar.write(bArr3, 0, i3);
                    i2 -= i3;
                }
            } else {
                int unsignedShort2 = bVar.readUnsignedShort();
                int length = unsignedShort2 - 2;
                if (length < 0) {
                    kotlinx.io.a.B("Invalid length");
                    return;
                }
                int length2 = bArr2.length;
                byte[] bArr4 = e0;
                if (length >= length2) {
                    bArr = new byte[bArr2.length];
                } else {
                    bArr = length >= bArr4.length ? new byte[bArr4.length] : null;
                }
                if (bArr != null) {
                    bVar.readFully(bArr);
                    if (in.swiggy.android.foodcartcommons.services.c.e0(bArr, bArr4) || in.swiggy.android.foodcartcommons.services.c.e0(bArr, bArr2)) {
                        bVar.a(length - bArr.length);
                    }
                }
                cVar.d(-1);
                cVar.d(b);
                cVar.r(unsignedShort2);
                if (bArr != null) {
                    length -= bArr.length;
                    cVar.write(bArr);
                }
                while (length > 0) {
                    int i4 = bVar.read(bArr3, 0, Math.min(length, 4096));
                    if (i4 < 0) {
                        break;
                    }
                    cVar.write(bArr3, 0, i4);
                    length -= i4;
                }
            }
        }
        kotlinx.io.a.B("Invalid marker");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0044 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:19:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x007d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x008e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0089 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0042 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0076 -> B:10:0x0042). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0042
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void C(java.io.BufferedInputStream r9, java.io.BufferedOutputStream r10) {
        /*
            r8 = this;
            boolean r0 = androidx.exifinterface.media.g.v
            if (r0 == 0) goto L25
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "savePngAttributes starting with (inputStream: "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r1 = ", outputStream: "
            r0.append(r1)
            r0.append(r10)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ExifInterface"
            android.util.Log.d(r1, r0)
        L25:
            androidx.exifinterface.media.b r0 = new androidx.exifinterface.media.b
            r0.<init>(r9)
            androidx.camera.core.impl.utils.c r9 = new androidx.camera.core.impl.utils.c
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            r9.<init>(r10, r1)
            byte[] r10 = androidx.exifinterface.media.g.I
            int r10 = r10.length
            in.swiggy.android.foodcartcommons.services.c.n(r0, r9, r10)
            androidx.exifinterface.media.c r10 = r8.t
            r1 = 1
            r2 = 0
            if (r10 != 0) goto L41
            boolean r10 = r8.u
            if (r10 == 0) goto L76
        L41:
            r10 = r1
        L42:
            if (r1 != 0) goto L4b
            if (r10 == 0) goto L47
            goto L4b
        L47:
            in.swiggy.android.foodcartcommons.services.c.o(r0, r9)
            return
        L4b:
            int r3 = r0.readInt()
            int r4 = r0.readInt()
            r5 = 1229472850(0x49484452, float:820293.1)
            if (r4 != r5) goto L78
            r9.e(r3)
            r9.e(r4)
            int r3 = r3 + 4
            in.swiggy.android.foodcartcommons.services.c.n(r0, r9, r3)
            int r3 = r8.p
            if (r3 != 0) goto L6b
            r8.K(r9)
            r1 = r2
        L6b:
            androidx.exifinterface.media.c r3 = r8.t
            if (r3 == 0) goto L42
            boolean r3 = r8.u
            if (r3 != 0) goto L42
            r8.L(r9)
        L76:
            r10 = r2
            goto L42
        L78:
            r5 = 1700284774(0x65584966, float:6.383657E22)
            if (r4 != r5) goto L89
            if (r1 == 0) goto L89
            r8.K(r9)
            int r3 = r3 + 4
            r0.a(r3)
            r1 = r2
            goto L42
        L89:
            r5 = 1767135348(0x69545874, float:1.6044374E25)
            if (r4 != r5) goto Lbb
            byte[] r5 = androidx.exifinterface.media.g.J
            int r6 = r5.length
            if (r3 < r6) goto Lbb
            int r6 = r5.length
            byte[] r7 = new byte[r6]
            r0.readFully(r7)
            int r6 = r3 - r6
            int r6 = r6 + 4
            boolean r5 = java.util.Arrays.equals(r7, r5)
            if (r5 == 0) goto Lae
            androidx.exifinterface.media.c r10 = r8.t
            if (r10 == 0) goto Laa
            r8.L(r9)
        Laa:
            r0.a(r6)
            goto L76
        Lae:
            r9.e(r3)
            r9.e(r4)
            r9.write(r7)
            in.swiggy.android.foodcartcommons.services.c.n(r0, r9, r6)
            goto L42
        Lbb:
            r9.e(r3)
            r9.e(r4)
            int r3 = r3 + 4
            in.swiggy.android.foodcartcommons.services.c.n(r0, r9, r3)
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.g.C(java.io.BufferedInputStream, java.io.BufferedOutputStream):void");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 6971. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final void D(java.io.BufferedInputStream r23, java.io.BufferedOutputStream r24) {
        /*
            Method dump skipped, instruction units count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.g.D(java.io.BufferedInputStream, java.io.BufferedOutputStream):void");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:115:0x0258 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x025a  */
    /* JADX WARN: Code duplicated, block: B:117:0x026d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0279 A[LOOP:1: B:118:0x0276->B:120:0x0279, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:123:0x0298 A[LOOP:2: B:122:0x0296->B:123:0x0298, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:125:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c0 A[LOOP:3: B:126:0x02bd->B:128:0x02c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:131:0x0303 A[LOOP:4: B:130:0x0301->B:131:0x0303, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:133:0x0322  */
    /* JADX WARN: Code duplicated, block: B:136:0x0331 A[LOOP:5: B:134:0x032e->B:136:0x0331, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:139:0x0350 A[LOOP:6: B:138:0x034e->B:139:0x0350, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:141:0x0368  */
    /* JADX WARN: Code duplicated, block: B:144:0x0379 A[LOOP:7: B:142:0x0376->B:144:0x0379, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:146:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:149:0x03bb A[LOOP:8: B:147:0x03b8->B:149:0x03bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:151:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:154:0x03e1 A[LOOP:9: B:152:0x03de->B:154:0x03e1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:156:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:157:0x0404  */
    /* JADX WARN: Instruction removed from duplicated block: B:116:0x025a, please report this as an issue */
    public final void E(String str, String str2) {
        String str3;
        int i2;
        d dVar;
        int[] iArr;
        HashMap[] mapArr;
        String[] strArrSplit;
        int[] iArr2;
        int i3;
        String[] strArrSplit2;
        long[] jArr;
        int i4;
        int i5;
        String[] strArrSplit3;
        e[] eVarArr;
        int i6;
        String[] strArrSplit4;
        int length;
        int[] iArr3;
        int i7;
        ByteBuffer byteBufferWrap;
        int i8;
        String[] strArrSplit5;
        int length2;
        e[] eVarArr2;
        int i9;
        ByteBuffer byteBufferWrap2;
        int i10;
        String[] strArrSplit6;
        int length3;
        double[] dArr;
        int i11;
        ByteBuffer byteBufferWrap3;
        int i12;
        char c2;
        String strReplaceAll = str2;
        boolean zEquals = "ISOSpeedRatings".equals(str);
        boolean z2 = v;
        if (zEquals) {
            if (z2) {
                Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str3 = "PhotographicSensitivity";
        } else {
            str3 = str;
        }
        int i13 = 2;
        int i14 = 1;
        if (strReplaceAll != null) {
            if (b0.contains(str3) && !strReplaceAll.contains(RemoteSettings.FORWARD_SLASH_STRING)) {
                try {
                    strReplaceAll = e.b(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException unused) {
                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
            } else if (str3.equals("GPSTimeStamp")) {
                Matcher matcher = g0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else if ("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) {
                boolean zFind = h0.matcher(strReplaceAll).find();
                boolean zFind2 = i0.matcher(strReplaceAll).find();
                if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll("-", ":");
                }
            }
        }
        boolean zEquals2 = "Xmp".equals(str3);
        char c3 = '\f';
        int i15 = 9;
        int i16 = 4;
        HashMap[] mapArr2 = this.f10637f;
        if (zEquals2) {
            boolean z3 = mapArr2[0].containsKey("Xmp") || mapArr2[5].containsKey("Xmp");
            int i17 = this.f10635d;
            if (i17 != 4) {
                i2 = 0;
                c2 = (i17 == 9 || i17 == 15 || i17 == 12 || i17 == 13) ? (char) 2 : (char) 1;
            } else {
                i2 = 0;
                c2 = 3;
            }
            if ((c2 == 2 && (this.t != null || !z3)) || (c2 == 3 && !z3)) {
                this.t = strReplaceAll != null ? c.a(strReplaceAll) : null;
                return;
            }
        } else {
            i2 = 0;
        }
        int i18 = i2;
        while (i18 < X.length) {
            if ((i18 != i16 || this.f10640i) && (dVar = (d) a0[i18].get(str3)) != null) {
                int i19 = dVar.f10631d;
                int i20 = dVar.f10630c;
                if (strReplaceAll == null) {
                    mapArr2[i18].remove(str3);
                } else {
                    Pair pairQ = q(strReplaceAll);
                    int i21 = i15;
                    int i22 = -1;
                    if (i20 == ((Integer) pairQ.first).intValue() || i20 == ((Integer) pairQ.second).intValue()) {
                        i19 = i20;
                        iArr = U;
                        switch (i19) {
                            case 1:
                                mapArr = mapArr2;
                                mapArr[i18].put(str3, c.a(strReplaceAll));
                                continue;
                                continue;
                                continue;
                            case 2:
                            case 7:
                                mapArr = mapArr2;
                                mapArr[i18].put(str3, c.b(strReplaceAll));
                                continue;
                                continue;
                                continue;
                            case 3:
                                mapArr = mapArr2;
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                while (i3 < strArrSplit.length) {
                                    iArr2[i3] = Integer.parseInt(strArrSplit[i3]);
                                }
                                mapArr[i18].put(str3, c.g(iArr2, this.f10639h));
                                continue;
                                continue;
                                continue;
                            case 4:
                                mapArr = mapArr2;
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                while (i4 < strArrSplit2.length) {
                                    jArr[i4] = Long.parseLong(strArrSplit2[i4]);
                                }
                                mapArr[i18].put(str3, c.d(jArr, this.f10639h));
                                continue;
                                continue;
                                continue;
                            case 5:
                                i5 = -1;
                                mapArr = mapArr2;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                eVarArr = new e[strArrSplit3.length];
                                i6 = i2;
                                while (i6 < strArrSplit3.length) {
                                    String[] strArrSplit7 = strArrSplit3[i6].split(RemoteSettings.FORWARD_SLASH_STRING, i5);
                                    eVarArr[i6] = new e(0, (long) Double.parseDouble(strArrSplit7[i2]), (long) Double.parseDouble(strArrSplit7[i14]));
                                    i6++;
                                    i5 = -1;
                                }
                                mapArr[i18].put(str3, c.e(eVarArr, this.f10639h));
                                continue;
                                continue;
                                continue;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (z2) {
                                    Log.d("ExifInterface", "Data format isn't one of expected formats: " + i19);
                                }
                                break;
                            case 9:
                                mapArr = mapArr2;
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                while (i7 < strArrSplit4.length) {
                                    iArr3[i7] = Integer.parseInt(strArrSplit4[i7]);
                                }
                                HashMap map = mapArr[i18];
                                ByteOrder byteOrder = this.f10639h;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[i21] * length]);
                                byteBufferWrap.order(byteOrder);
                                while (i8 < length) {
                                    byteBufferWrap.putInt(iArr3[i8]);
                                }
                                map.put(str3, new c(i21, byteBufferWrap.array(), length));
                                continue;
                                continue;
                                continue;
                            case 10:
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                eVarArr2 = new e[length2];
                                i9 = i2;
                                while (i9 < strArrSplit5.length) {
                                    String[] strArrSplit8 = strArrSplit5[i9].split(RemoteSettings.FORWARD_SLASH_STRING, i22);
                                    eVarArr2[i9] = new e(0, (long) Double.parseDouble(strArrSplit8[i2]), (long) Double.parseDouble(strArrSplit8[i14]));
                                    i9++;
                                    mapArr2 = mapArr2;
                                    i22 = -1;
                                }
                                mapArr = mapArr2;
                                HashMap map2 = mapArr[i18];
                                ByteOrder byteOrder2 = this.f10639h;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                byteBufferWrap2.order(byteOrder2);
                                while (i10 < length2) {
                                    e eVar = eVarArr2[i10];
                                    byteBufferWrap2.putInt((int) eVar.f10632a);
                                    byteBufferWrap2.putInt((int) eVar.b);
                                }
                                map2.put(str3, new c(10, byteBufferWrap2.array(), length2));
                                continue;
                                continue;
                                continue;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                while (i11 < strArrSplit6.length) {
                                    dArr[i11] = Double.parseDouble(strArrSplit6[i11]);
                                }
                                HashMap map3 = mapArr2[i18];
                                ByteOrder byteOrder3 = this.f10639h;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[c3] * length3]);
                                byteBufferWrap3.order(byteOrder3);
                                i12 = i2;
                                while (i12 < length3) {
                                    int i23 = i12;
                                    byteBufferWrap3.putDouble(dArr[i23]);
                                    i12 = i23 + 1;
                                }
                                map3.put(str3, new c(12, byteBufferWrap3.array(), length3));
                                break;
                        }
                    } else if (i19 != -1 && (i19 == ((Integer) pairQ.first).intValue() || i19 == ((Integer) pairQ.second).intValue())) {
                        iArr = U;
                        switch (i19) {
                            case 1:
                                mapArr = mapArr2;
                                mapArr[i18].put(str3, c.a(strReplaceAll));
                                continue;
                                continue;
                                continue;
                            case 2:
                            case 7:
                                mapArr = mapArr2;
                                mapArr[i18].put(str3, c.b(strReplaceAll));
                                continue;
                                continue;
                                continue;
                            case 3:
                                mapArr = mapArr2;
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                for (i3 = i2; i3 < strArrSplit.length; i3++) {
                                    iArr2[i3] = Integer.parseInt(strArrSplit[i3]);
                                }
                                mapArr[i18].put(str3, c.g(iArr2, this.f10639h));
                                continue;
                                continue;
                                continue;
                            case 4:
                                mapArr = mapArr2;
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                for (i4 = i2; i4 < strArrSplit2.length; i4++) {
                                    jArr[i4] = Long.parseLong(strArrSplit2[i4]);
                                }
                                mapArr[i18].put(str3, c.d(jArr, this.f10639h));
                                continue;
                                continue;
                                continue;
                            case 5:
                                i5 = -1;
                                mapArr = mapArr2;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                eVarArr = new e[strArrSplit3.length];
                                i6 = i2;
                                while (i6 < strArrSplit3.length) {
                                    String[] strArrSplit9 = strArrSplit3[i6].split(RemoteSettings.FORWARD_SLASH_STRING, i5);
                                    eVarArr[i6] = new e(0, (long) Double.parseDouble(strArrSplit9[i2]), (long) Double.parseDouble(strArrSplit9[i14]));
                                    i6++;
                                    i5 = -1;
                                }
                                mapArr[i18].put(str3, c.e(eVarArr, this.f10639h));
                                continue;
                                continue;
                                continue;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (z2) {
                                    Log.d("ExifInterface", "Data format isn't one of expected formats: " + i19);
                                }
                                break;
                            case 9:
                                mapArr = mapArr2;
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                for (i7 = i2; i7 < strArrSplit4.length; i7++) {
                                    iArr3[i7] = Integer.parseInt(strArrSplit4[i7]);
                                }
                                HashMap map4 = mapArr[i18];
                                ByteOrder byteOrder4 = this.f10639h;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[i21] * length]);
                                byteBufferWrap.order(byteOrder4);
                                for (i8 = i2; i8 < length; i8++) {
                                    byteBufferWrap.putInt(iArr3[i8]);
                                }
                                map4.put(str3, new c(i21, byteBufferWrap.array(), length));
                                continue;
                                continue;
                                continue;
                            case 10:
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                eVarArr2 = new e[length2];
                                i9 = i2;
                                while (i9 < strArrSplit5.length) {
                                    String[] strArrSplit10 = strArrSplit5[i9].split(RemoteSettings.FORWARD_SLASH_STRING, i22);
                                    eVarArr2[i9] = new e(0, (long) Double.parseDouble(strArrSplit10[i2]), (long) Double.parseDouble(strArrSplit10[i14]));
                                    i9++;
                                    mapArr2 = mapArr2;
                                    i22 = -1;
                                }
                                mapArr = mapArr2;
                                HashMap map5 = mapArr[i18];
                                ByteOrder byteOrder5 = this.f10639h;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                byteBufferWrap2.order(byteOrder5);
                                for (i10 = i2; i10 < length2; i10++) {
                                    e eVar2 = eVarArr2[i10];
                                    byteBufferWrap2.putInt((int) eVar2.f10632a);
                                    byteBufferWrap2.putInt((int) eVar2.b);
                                }
                                map5.put(str3, new c(10, byteBufferWrap2.array(), length2));
                                continue;
                                continue;
                                continue;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                for (i11 = i2; i11 < strArrSplit6.length; i11++) {
                                    dArr[i11] = Double.parseDouble(strArrSplit6[i11]);
                                }
                                HashMap map6 = mapArr2[i18];
                                ByteOrder byteOrder6 = this.f10639h;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[c3] * length3]);
                                byteBufferWrap3.order(byteOrder6);
                                i12 = i2;
                                while (i12 < length3) {
                                    int i24 = i12;
                                    byteBufferWrap3.putDouble(dArr[i24]);
                                    i12 = i24 + 1;
                                }
                                map6.put(str3, new c(12, byteBufferWrap3.array(), length3));
                                break;
                        }
                    } else if (i20 == i14 || i20 == 7 || i20 == i13) {
                        i19 = i20;
                        iArr = U;
                        switch (i19) {
                            case 1:
                                mapArr = mapArr2;
                                mapArr[i18].put(str3, c.a(strReplaceAll));
                                continue;
                                continue;
                                continue;
                            case 2:
                            case 7:
                                mapArr = mapArr2;
                                mapArr[i18].put(str3, c.b(strReplaceAll));
                                continue;
                                continue;
                                continue;
                            case 3:
                                mapArr = mapArr2;
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                while (i3 < strArrSplit.length) {
                                    iArr2[i3] = Integer.parseInt(strArrSplit[i3]);
                                }
                                mapArr[i18].put(str3, c.g(iArr2, this.f10639h));
                                continue;
                                continue;
                                continue;
                            case 4:
                                mapArr = mapArr2;
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                while (i4 < strArrSplit2.length) {
                                    jArr[i4] = Long.parseLong(strArrSplit2[i4]);
                                }
                                mapArr[i18].put(str3, c.d(jArr, this.f10639h));
                                continue;
                                continue;
                                continue;
                            case 5:
                                i5 = -1;
                                mapArr = mapArr2;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                eVarArr = new e[strArrSplit3.length];
                                i6 = i2;
                                while (i6 < strArrSplit3.length) {
                                    String[] strArrSplit11 = strArrSplit3[i6].split(RemoteSettings.FORWARD_SLASH_STRING, i5);
                                    eVarArr[i6] = new e(0, (long) Double.parseDouble(strArrSplit11[i2]), (long) Double.parseDouble(strArrSplit11[i14]));
                                    i6++;
                                    i5 = -1;
                                }
                                mapArr[i18].put(str3, c.e(eVarArr, this.f10639h));
                                continue;
                                continue;
                                continue;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (z2) {
                                    Log.d("ExifInterface", "Data format isn't one of expected formats: " + i19);
                                }
                                break;
                            case 9:
                                mapArr = mapArr2;
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                while (i7 < strArrSplit4.length) {
                                    iArr3[i7] = Integer.parseInt(strArrSplit4[i7]);
                                }
                                HashMap map7 = mapArr[i18];
                                ByteOrder byteOrder7 = this.f10639h;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[i21] * length]);
                                byteBufferWrap.order(byteOrder7);
                                while (i8 < length) {
                                    byteBufferWrap.putInt(iArr3[i8]);
                                }
                                map7.put(str3, new c(i21, byteBufferWrap.array(), length));
                                continue;
                                continue;
                                continue;
                            case 10:
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                eVarArr2 = new e[length2];
                                i9 = i2;
                                while (i9 < strArrSplit5.length) {
                                    String[] strArrSplit12 = strArrSplit5[i9].split(RemoteSettings.FORWARD_SLASH_STRING, i22);
                                    eVarArr2[i9] = new e(0, (long) Double.parseDouble(strArrSplit12[i2]), (long) Double.parseDouble(strArrSplit12[i14]));
                                    i9++;
                                    mapArr2 = mapArr2;
                                    i22 = -1;
                                }
                                mapArr = mapArr2;
                                HashMap map8 = mapArr[i18];
                                ByteOrder byteOrder8 = this.f10639h;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                byteBufferWrap2.order(byteOrder8);
                                while (i10 < length2) {
                                    e eVar3 = eVarArr2[i10];
                                    byteBufferWrap2.putInt((int) eVar3.f10632a);
                                    byteBufferWrap2.putInt((int) eVar3.b);
                                }
                                map8.put(str3, new c(10, byteBufferWrap2.array(), length2));
                                continue;
                                continue;
                                continue;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                while (i11 < strArrSplit6.length) {
                                    dArr[i11] = Double.parseDouble(strArrSplit6[i11]);
                                }
                                HashMap map9 = mapArr2[i18];
                                ByteOrder byteOrder9 = this.f10639h;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[c3] * length3]);
                                byteBufferWrap3.order(byteOrder9);
                                i12 = i2;
                                while (i12 < length3) {
                                    int i25 = i12;
                                    byteBufferWrap3.putDouble(dArr[i25]);
                                    i12 = i25 + 1;
                                }
                                map9.put(str3, new c(12, byteBufferWrap3.array(), length3));
                                break;
                        }
                    } else if (z2) {
                        StringBuilder sbV = w.v("Given tag (", str3, ") value didn't match with one of expected formats: ");
                        String[] strArr = T;
                        sbV.append(strArr[i20]);
                        sbV.append(i19 == -1 ? "" : ", " + strArr[i19]);
                        sbV.append(" (guess: ");
                        sbV.append(strArr[((Integer) pairQ.first).intValue()]);
                        sbV.append(((Integer) pairQ.second).intValue() != -1 ? ", " + strArr[((Integer) pairQ.second).intValue()] : "");
                        sbV.append(")");
                        Log.d("ExifInterface", sbV.toString());
                    }
                    mapArr = mapArr2;
                }
                i14 = i14;
                mapArr = mapArr2;
            } else {
                i14 = i14;
                mapArr = mapArr2;
            }
            i18++;
            i14 = i14;
            mapArr2 = mapArr;
            i13 = 2;
            c3 = '\f';
            i15 = 9;
            i16 = 4;
        }
    }

    public final void F(b bVar) throws Throwable {
        String str;
        c cVar;
        int i2;
        HashMap map = this.f10637f[4];
        c cVar2 = (c) map.get("Compression");
        if (cVar2 == null) {
            this.o = 6;
            r(bVar, map);
            return;
        }
        int i3 = cVar2.i(this.f10639h);
        this.o = i3;
        int i4 = 1;
        if (i3 != 1) {
            if (i3 == 6) {
                r(bVar, map);
                return;
            } else if (i3 != 7) {
                return;
            }
        }
        c cVar3 = (c) map.get("BitsPerSample");
        String str2 = "ExifInterface";
        if (cVar3 != null) {
            int[] iArr = (int[]) cVar3.k(this.f10639h);
            int[] iArr2 = y;
            if (Arrays.equals(iArr2, iArr) || (this.f10635d == 3 && (cVar = (c) map.get("PhotometricInterpretation")) != null && (((i2 = cVar.i(this.f10639h)) == 1 && Arrays.equals(iArr, z)) || (i2 == 6 && Arrays.equals(iArr, iArr2))))) {
                c cVar4 = (c) map.get("StripOffsets");
                c cVar5 = (c) map.get("StripByteCounts");
                if (cVar4 == null || cVar5 == null) {
                    return;
                }
                long[] jArrM = in.swiggy.android.foodcartcommons.services.c.m(cVar4.k(this.f10639h));
                long[] jArrM2 = in.swiggy.android.foodcartcommons.services.c.m(cVar5.k(this.f10639h));
                if (jArrM == null || jArrM.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrM2 == null || jArrM2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrM.length != jArrM2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j2 = 0;
                for (long j3 : jArrM2) {
                    j2 += j3;
                }
                int i5 = (int) j2;
                byte[] bArr = new byte[i5];
                this.f10642k = true;
                this.f10641j = true;
                this.f10640i = true;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                while (i6 < jArrM.length) {
                    int i9 = (int) jArrM[i6];
                    int i10 = (int) jArrM2[i6];
                    if (i6 < jArrM.length - i4) {
                        str = str2;
                        if (i9 + i10 != jArrM[i6 + 1]) {
                            this.f10642k = false;
                        }
                    } else {
                        str = str2;
                    }
                    int i11 = i9 - i7;
                    if (i11 < 0) {
                        Log.d(str, "Invalid strip offset value");
                        return;
                    }
                    String str3 = str;
                    try {
                        bVar.a(i11);
                        int i12 = i7 + i11;
                        byte[] bArr2 = new byte[i10];
                        try {
                            bVar.readFully(bArr2);
                            i7 = i12 + i10;
                            System.arraycopy(bArr2, 0, bArr, i8, i10);
                            i8 += i10;
                            i6++;
                            str2 = str3;
                            i4 = 1;
                        } catch (EOFException unused) {
                            Log.d(str3, "Failed to read " + i10 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d(str3, "Failed to skip " + i11 + " bytes.");
                        return;
                    }
                }
                this.n = bArr;
                if (this.f10642k) {
                    this.f10643l = (int) jArrM[0];
                    this.f10644m = i5;
                    return;
                }
                return;
            }
        }
        if (v) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void G(int i2, int i3) throws Throwable {
        HashMap[] mapArr = this.f10637f;
        boolean zIsEmpty = mapArr[i2].isEmpty();
        boolean z2 = v;
        if (zIsEmpty || mapArr[i3].isEmpty()) {
            if (z2) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        c cVar = (c) mapArr[i2].get("ImageLength");
        c cVar2 = (c) mapArr[i2].get("ImageWidth");
        c cVar3 = (c) mapArr[i3].get("ImageLength");
        c cVar4 = (c) mapArr[i3].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            if (z2) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (cVar3 == null || cVar4 == null) {
            if (z2) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int i4 = cVar.i(this.f10639h);
        int i5 = cVar2.i(this.f10639h);
        int i6 = cVar3.i(this.f10639h);
        int i7 = cVar4.i(this.f10639h);
        if (i4 >= i6 || i5 >= i7) {
            return;
        }
        HashMap map = mapArr[i2];
        mapArr[i2] = mapArr[i3];
        mapArr[i3] = map;
    }

    public final void H(f fVar, int i2) throws Throwable {
        c cVarF;
        c cVarF2;
        HashMap[] mapArr = this.f10637f;
        c cVar = (c) mapArr[i2].get("DefaultCropSize");
        c cVar2 = (c) mapArr[i2].get("SensorTopBorder");
        c cVar3 = (c) mapArr[i2].get("SensorLeftBorder");
        c cVar4 = (c) mapArr[i2].get("SensorBottomBorder");
        c cVar5 = (c) mapArr[i2].get("SensorRightBorder");
        if (cVar != null) {
            int i3 = cVar.f10626a;
            ByteOrder byteOrder = this.f10639h;
            if (i3 == 5) {
                e[] eVarArr = (e[]) cVar.k(byteOrder);
                if (eVarArr == null || eVarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(eVarArr));
                    return;
                } else {
                    cVarF = c.e(new e[]{eVarArr[0]}, this.f10639h);
                    cVarF2 = c.e(new e[]{eVarArr[1]}, this.f10639h);
                }
            } else {
                int[] iArr = (int[]) cVar.k(byteOrder);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                cVarF = c.f(iArr[0], this.f10639h);
                cVarF2 = c.f(iArr[1], this.f10639h);
            }
            mapArr[i2].put("ImageWidth", cVarF);
            mapArr[i2].put("ImageLength", cVarF2);
            return;
        }
        if (cVar2 != null && cVar3 != null && cVar4 != null && cVar5 != null) {
            int i4 = cVar2.i(this.f10639h);
            int i5 = cVar4.i(this.f10639h);
            int i6 = cVar5.i(this.f10639h);
            int i7 = cVar3.i(this.f10639h);
            if (i5 <= i4 || i6 <= i7) {
                return;
            }
            c cVarF3 = c.f(i5 - i4, this.f10639h);
            c cVarF4 = c.f(i6 - i7, this.f10639h);
            mapArr[i2].put("ImageLength", cVarF3);
            mapArr[i2].put("ImageWidth", cVarF4);
            return;
        }
        c cVar6 = (c) mapArr[i2].get("ImageLength");
        c cVar7 = (c) mapArr[i2].get("ImageWidth");
        if (cVar6 == null || cVar7 == null) {
            c cVar8 = (c) mapArr[i2].get("JPEGInterchangeFormat");
            c cVar9 = (c) mapArr[i2].get("JPEGInterchangeFormatLength");
            if (cVar8 == null || cVar9 == null) {
                return;
            }
            int i8 = cVar8.i(this.f10639h);
            int i9 = cVar8.i(this.f10639h);
            fVar.seek(i8);
            byte[] bArr = new byte[i9];
            fVar.readFully(bArr);
            g(new b(bArr), i8, i2);
        }
    }

    public final void I() throws Throwable {
        G(0, 5);
        G(0, 4);
        G(5, 4);
        HashMap[] mapArr = this.f10637f;
        c cVar = (c) mapArr[1].get("PixelXDimension");
        c cVar2 = (c) mapArr[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            mapArr[0].put("ImageWidth", cVar);
            mapArr[0].put("ImageLength", cVar2);
        }
        if (mapArr[4].isEmpty() && s(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!s(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        A(0, "ThumbnailOrientation", "Orientation");
        A(0, "ThumbnailImageLength", "ImageLength");
        A(0, "ThumbnailImageWidth", "ImageWidth");
        A(5, "ThumbnailOrientation", "Orientation");
        A(5, "ThumbnailImageLength", "ImageLength");
        A(5, "ThumbnailImageWidth", "ImageWidth");
        A(4, "Orientation", "ThumbnailOrientation");
        A(4, "ImageLength", "ThumbnailImageLength");
        A(4, "ImageWidth", "ThumbnailImageWidth");
    }

    public final int J(androidx.camera.core.impl.utils.c cVar) throws IOException {
        HashMap[] mapArr;
        int i2;
        int[] iArr;
        int i3;
        d[][] dVarArr = X;
        int[] iArr2 = new int[dVarArr.length];
        int[] iArr3 = new int[dVarArr.length];
        d[] dVarArr2 = Y;
        for (d dVar : dVarArr2) {
            z(dVar.b);
        }
        if (this.f10640i) {
            if (this.f10641j) {
                z("StripOffsets");
                z("StripByteCounts");
            } else {
                z("JPEGInterchangeFormat");
                z("JPEGInterchangeFormatLength");
            }
        }
        int i4 = 0;
        while (true) {
            int length = dVarArr.length;
            mapArr = this.f10637f;
            if (i4 >= length) {
                break;
            }
            Iterator it = mapArr[i4].entrySet().iterator();
            while (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() == null) {
                    it.remove();
                }
            }
            i4++;
        }
        if (mapArr[1].isEmpty()) {
            i2 = 1;
        } else {
            i2 = 1;
            mapArr[0].put(dVarArr2[1].b, c.c(0L, this.f10639h));
        }
        if (!mapArr[2].isEmpty()) {
            mapArr[r7].put(dVarArr2[2].b, c.c(0L, this.f10639h));
        }
        if (!mapArr[3].isEmpty()) {
            mapArr[i2].put(dVarArr2[3].b, c.c(0L, this.f10639h));
        }
        int i5 = 4;
        if (this.f10640i) {
            if (this.f10641j) {
                mapArr[4].put("StripOffsets", c.f(0, this.f10639h));
                mapArr[4].put("StripByteCounts", c.f(this.f10644m, this.f10639h));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", c.c(0L, this.f10639h));
                mapArr[4].put("JPEGInterchangeFormatLength", c.c(this.f10644m, this.f10639h));
            }
        }
        int i6 = 0;
        while (true) {
            int length2 = dVarArr.length;
            iArr = U;
            if (i6 >= length2) {
                break;
            }
            Iterator it2 = mapArr[i6].entrySet().iterator();
            int i7 = 0;
            while (it2.hasNext()) {
                c cVar2 = (c) ((Map.Entry) it2.next()).getValue();
                cVar2.getClass();
                int i8 = iArr[cVar2.f10626a] * cVar2.b;
                if (i8 > 4) {
                    i7 += i8;
                }
            }
            iArr3[i6] = iArr3[i6] + i7;
            i6++;
        }
        int size = 8;
        for (int i9 = 0; i9 < dVarArr.length; i9++) {
            if (!mapArr[i9].isEmpty()) {
                iArr2[i9] = size;
                size = (mapArr[i9].size() * 12) + 6 + iArr3[i9] + size;
            }
        }
        if (this.f10640i) {
            if (this.f10641j) {
                mapArr[4].put("StripOffsets", c.f(size, this.f10639h));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", c.c(size, this.f10639h));
            }
            this.f10643l = size;
            size += this.f10644m;
        }
        if (this.f10635d == 4) {
            size += 8;
        }
        if (v) {
            for (int i10 = 0; i10 < dVarArr.length; i10++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i10), Integer.valueOf(iArr2[i10]), Integer.valueOf(mapArr[i10].size()), Integer.valueOf(iArr3[i10]), Integer.valueOf(size)));
            }
        }
        if (!mapArr[i2].isEmpty()) {
            mapArr[0].put(dVarArr2[i2].b, c.c(iArr2[i2], this.f10639h));
        }
        if (!mapArr[r6].isEmpty()) {
            mapArr[0].put(dVarArr2[r6].b, c.c(iArr2[2], this.f10639h));
        }
        if (!mapArr[r6].isEmpty()) {
            mapArr[i2].put(dVarArr2[r6].b, c.c(iArr2[3], this.f10639h));
        }
        int i11 = this.f10635d;
        if (i11 == 4) {
            if (size > 65535) {
                defpackage.e.f(l.j(size, "Size of exif data (", " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)"));
                return 0;
            }
            cVar.r(size);
            cVar.write(e0);
        } else if (i11 == 13) {
            cVar.e(size);
            cVar.e(1700284774);
        } else if (i11 == 14) {
            cVar.write(M);
            cVar.e(size);
        }
        int size2 = ((DataOutputStream) cVar.f1551c).size();
        cVar.k(this.f10639h == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        cVar.a(this.f10639h);
        cVar.r(42);
        cVar.q(8L);
        int i12 = 0;
        while (i12 < dVarArr.length) {
            if (mapArr[i12].isEmpty()) {
                i3 = i5;
            } else {
                cVar.r(mapArr[i12].size());
                int size3 = (mapArr[i12].size() * 12) + iArr2[i12] + 2 + i5;
                for (Map.Entry entry : mapArr[i12].entrySet()) {
                    int i13 = ((d) a0[i12].get(entry.getKey())).f10629a;
                    c cVar3 = (c) entry.getValue();
                    cVar3.getClass();
                    int i14 = cVar3.b;
                    int i15 = cVar3.f10626a;
                    int i16 = iArr[i15] * i14;
                    cVar.r(i13);
                    cVar.r(i15);
                    cVar.e(i14);
                    if (i16 > 4) {
                        cVar.q(size3);
                        size3 += i16;
                    } else {
                        cVar.write(cVar3.f10628d);
                        if (i16 < 4) {
                            while (i16 < 4) {
                                cVar.d(0);
                                i16++;
                            }
                        }
                    }
                    i5 = 4;
                }
                int i17 = i5;
                if (i12 != 0 || mapArr[i17].isEmpty()) {
                    cVar.q(0L);
                } else {
                    cVar.q(iArr2[i17]);
                }
                Iterator it3 = mapArr[i12].entrySet().iterator();
                while (it3.hasNext()) {
                    byte[] bArr = ((c) ((Map.Entry) it3.next()).getValue()).f10628d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
                i3 = 4;
            }
            i12++;
            i5 = i3;
        }
        if (this.f10640i) {
            cVar.write(o());
        }
        if (this.f10635d == 14 && size % 2 == i2) {
            cVar.d(0);
        }
        cVar.a(ByteOrder.BIG_ENDIAN);
        return size2;
    }

    public final void K(androidx.camera.core.impl.utils.c cVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.p = ((DataOutputStream) cVar.f1551c).size() + J(new androidx.camera.core.impl.utils.c(byteArrayOutputStream, ByteOrder.BIG_ENDIAN));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        cVar.write(byteArray);
        CRC32 crc32 = new CRC32();
        crc32.update(byteArray, 4, byteArray.length - 4);
        cVar.e((int) crc32.getValue());
    }

    public final void L(androidx.camera.core.impl.utils.c cVar) throws IOException {
        cVar.e(this.t.f10628d.length + 22);
        CRC32 crc32 = new CRC32();
        cVar.e(1767135348);
        crc32.update(PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE);
        crc32.update(26964);
        crc32.update(6902872);
        crc32.update(1767135348);
        byte[] bArr = J;
        cVar.write(bArr);
        crc32.update(bArr);
        cVar.write(this.t.f10628d);
        crc32.update(this.t.f10628d);
        cVar.e((int) crc32.getValue());
        this.u = true;
    }

    public final void a() {
        String strC = c("DateTimeOriginal");
        HashMap[] mapArr = this.f10637f;
        if (strC != null && c("DateTime") == null) {
            mapArr[0].put("DateTime", c.b(strC));
        }
        if (c("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", c.c(0L, this.f10639h));
        }
        if (c("ImageLength") == null) {
            mapArr[0].put("ImageLength", c.c(0L, this.f10639h));
        }
        if (c("Orientation") == null) {
            mapArr[0].put("Orientation", c.c(0L, this.f10639h));
        }
        if (c("LightSource") == null) {
            mapArr[1].put("LightSource", c.c(0L, this.f10639h));
        }
    }

    public final String c(String str) {
        if (str == null) {
            com.google.gson.internal.c.s("tag shouldn't be null");
            return null;
        }
        c cVarE = e(str);
        if (cVarE != null) {
            int i2 = cVarE.f10626a;
            if (str.equals("GPSTimeStamp")) {
                if (i2 != 5 && i2 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i2);
                    return null;
                }
                e[] eVarArr = (e[]) cVarE.k(this.f10639h);
                if (eVarArr == null || eVarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr));
                    return null;
                }
                e eVar = eVarArr[0];
                Integer numValueOf = Integer.valueOf((int) (eVar.f10632a / eVar.b));
                e eVar2 = eVarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (eVar2.f10632a / eVar2.b));
                e eVar3 = eVarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (eVar3.f10632a / eVar3.b)));
            }
            boolean zContains = b0.contains(str);
            ByteOrder byteOrder = this.f10639h;
            if (!zContains) {
                return cVarE.j(byteOrder);
            }
            try {
                return Double.toString(cVarE.h(byteOrder));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int d(int i2, String str) {
        c cVarE = e(str);
        if (cVarE != null) {
            try {
                return cVarE.i(this.f10639h);
            } catch (NumberFormatException unused) {
            }
        }
        return i2;
    }

    public final c e(String str) {
        c cVar;
        int i2;
        c cVar2;
        if (str == null) {
            com.google.gson.internal.c.s("tag shouldn't be null");
            return null;
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (v) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && (i2 = this.f10635d) != 4 && ((i2 == 9 || i2 == 15 || i2 == 12 || i2 == 13) && (cVar2 = this.t) != null)) {
            return cVar2;
        }
        for (int i3 = 0; i3 < X.length; i3++) {
            c cVar3 = (c) this.f10637f[i3].get(str);
            if (cVar3 != null) {
                return cVar3;
            }
        }
        if (!"Xmp".equals(str) || (cVar = this.t) == null) {
            return null;
        }
        return cVar;
    }

    public final void f(f fVar, int i2) {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i3;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 28) {
            kotlinx.io.a.y("Reading EXIF from HEIC files is supported from SDK 28 and above");
            return;
        }
        if (i2 == 15 && i4 < 31) {
            kotlinx.io.a.y("Reading EXIF from AVIF files is supported from SDK 31 and above");
            return;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                in.swiggy.android.widget.instamart.grid.di.a.y(mediaMetadataRetriever, new a(fVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.f10637f;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", c.f(Integer.parseInt(strExtractMetadata), this.f10639h));
                }
                if (strExtractMetadata3 != null) {
                    mapArr[0].put("ImageLength", c.f(Integer.parseInt(strExtractMetadata3), this.f10639h));
                }
                if (strExtractMetadata2 != null) {
                    int i5 = Integer.parseInt(strExtractMetadata2);
                    if (i5 == 90) {
                        i3 = 6;
                    } else if (i5 != 180) {
                        i3 = i5 != 270 ? 1 : 8;
                    } else {
                        i3 = 3;
                    }
                    mapArr[0].put("Orientation", c.f(i3, this.f10639h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i6 = Integer.parseInt(strExtractMetadata4);
                    int i7 = Integer.parseInt(strExtractMetadata5);
                    if (i7 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fVar.seek(i6);
                    byte[] bArr = new byte[6];
                    fVar.readFully(bArr);
                    int i8 = i6 + 6;
                    int i9 = i7 - 6;
                    if (!Arrays.equals(bArr, e0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i9];
                    fVar.readFully(bArr2);
                    this.p = i8;
                    x(0, bArr2);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i10 = Integer.parseInt(strExtractMetadata8);
                    int i11 = Integer.parseInt(strExtractMetadata9);
                    long j2 = i10;
                    fVar.seek(j2);
                    byte[] bArr3 = new byte[i11];
                    fVar.readFully(bArr3);
                    this.t = new c(j2, bArr3, 1, i11);
                    this.u = true;
                }
                if (v) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + strExtractMetadata3 + ", rotation " + strExtractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e2) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e2);
            }
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void g(androidx.exifinterface.media.b r22, int r23, int r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.exifinterface.media.g.g(androidx.exifinterface.media.b, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:147:0x01ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:149:0x01ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:151:0x01b1  */
    public final int h(BufferedInputStream bufferedInputStream) throws Throwable {
        int i2;
        b bVar;
        int i3;
        b bVar2;
        int i4;
        int i5;
        int i6;
        long j2;
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i7 = 0;
        while (true) {
            byte[] bArr2 = A;
            if (i7 >= bArr2.length) {
                return 4;
            }
            if (bArr[i7] != bArr2[i7]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i8 = 0; i8 < bytes.length; i8++) {
                    if (bArr[i8] != bytes[i8]) {
                        b bVar3 = null;
                        int i9 = 1;
                        try {
                            bVar = new b(bArr);
                            try {
                                try {
                                    long j3 = bVar.readInt();
                                    byte[] bArr3 = new byte[4];
                                    bVar.readFully(bArr3);
                                    if (Arrays.equals(bArr3, B)) {
                                        if (j3 == 1) {
                                            j3 = bVar.readLong();
                                            j2 = 16;
                                            if (j3 < 16) {
                                            }
                                            bVar.close();
                                            i2 = 0;
                                            i3 = 0;
                                        } else {
                                            j2 = 8;
                                        }
                                        if (j3 > 5000) {
                                            j3 = 5000;
                                        }
                                        long j4 = j3 - j2;
                                        if (j4 < 8) {
                                            bVar.close();
                                            i2 = 0;
                                            i3 = 0;
                                        } else {
                                            byte[] bArr4 = new byte[4];
                                            long j5 = 0;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            boolean z4 = false;
                                            while (true) {
                                                if (j5 < j4 / 4) {
                                                    try {
                                                        bVar.readFully(bArr4);
                                                        if (j5 != 1) {
                                                            i2 = 0;
                                                            try {
                                                                if (Arrays.equals(bArr4, C)) {
                                                                    z2 = true;
                                                                } else if (Arrays.equals(bArr4, D)) {
                                                                    z3 = true;
                                                                } else if (Arrays.equals(bArr4, E) || Arrays.equals(bArr4, F)) {
                                                                    z4 = true;
                                                                }
                                                                if (!z2) {
                                                                    continue;
                                                                } else if (z3) {
                                                                    bVar.close();
                                                                    i3 = 12;
                                                                } else if (z4) {
                                                                    bVar.close();
                                                                    i3 = 15;
                                                                }
                                                            } catch (Exception e2) {
                                                                e = e2;
                                                                if (v) {
                                                                    Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                                }
                                                                if (bVar != null) {
                                                                    bVar.close();
                                                                }
                                                                i3 = i2;
                                                            }
                                                        }
                                                        j5++;
                                                    } catch (EOFException unused) {
                                                        i2 = 0;
                                                        bVar.close();
                                                        i3 = i2;
                                                    }
                                                } else {
                                                    i2 = 0;
                                                }
                                                bVar.close();
                                                i3 = i2;
                                            }
                                        }
                                    } else {
                                        bVar.close();
                                        i2 = 0;
                                        i3 = 0;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    i2 = 0;
                                }
                            } catch (Throwable th) {
                                th = th;
                                bVar3 = bVar;
                                if (bVar3 != null) {
                                    bVar3.close();
                                }
                                throw th;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            i2 = 0;
                            bVar = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (bVar3 != null) {
                                bVar3.close();
                            }
                            throw th;
                        }
                        if (i3 != 0) {
                            return i3;
                        }
                        try {
                            bVar2 = new b(bArr);
                            try {
                                ByteOrder byteOrderW = w(bVar2);
                                this.f10639h = byteOrderW;
                                bVar2.f10623c = byteOrderW;
                                short s = bVar2.readShort();
                                i4 = (s == 20306 || s == 21330) ? 1 : i2;
                                bVar2.close();
                            } catch (Exception unused2) {
                                if (bVar2 != null) {
                                    bVar2.close();
                                }
                                i4 = i2;
                            } catch (Throwable th3) {
                                th = th3;
                                bVar3 = bVar2;
                                if (bVar3 != null) {
                                    bVar3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused3) {
                            bVar2 = null;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        if (i4 != 0) {
                            return 7;
                        }
                        try {
                            b bVar4 = new b(bArr);
                            try {
                                ByteOrder byteOrderW2 = w(bVar4);
                                this.f10639h = byteOrderW2;
                                bVar4.f10623c = byteOrderW2;
                                i5 = bVar4.readShort() == 85 ? 1 : i2;
                                bVar4.close();
                            } catch (Exception unused4) {
                                bVar3 = bVar4;
                                if (bVar3 != null) {
                                    bVar3.close();
                                }
                                i5 = i2;
                            } catch (Throwable th5) {
                                th = th5;
                                bVar3 = bVar4;
                                if (bVar3 != null) {
                                    bVar3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused5) {
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        if (i5 != 0) {
                            return 10;
                        }
                        int i10 = i2;
                        while (true) {
                            byte[] bArr5 = I;
                            if (i10 >= bArr5.length) {
                                i6 = 1;
                                break;
                            }
                            if (bArr[i10] != bArr5[i10]) {
                                i6 = i2;
                                break;
                            }
                            i10++;
                        }
                        if (i6 != 0) {
                            return 13;
                        }
                        int i11 = i2;
                        while (true) {
                            byte[] bArr6 = K;
                            if (i11 >= bArr6.length) {
                                int i12 = i2;
                                while (true) {
                                    byte[] bArr7 = L;
                                    if (i12 >= bArr7.length) {
                                        break;
                                    }
                                    if (bArr[bArr6.length + i12 + 4] != bArr7[i12]) {
                                        break;
                                    }
                                    i12++;
                                }
                                if (i9 != 0) {
                                    return 14;
                                }
                                return i2;
                            }
                            if (bArr[i11] != bArr6[i11]) {
                                break;
                            }
                            i11++;
                        }
                        i9 = i2;
                        if (i9 != 0) {
                            return 14;
                        }
                        return i2;
                    }
                }
                return 9;
            }
            i7++;
        }
    }

    public final void i(f fVar) throws Throwable {
        int i2;
        int i3;
        l(fVar);
        HashMap[] mapArr = this.f10637f;
        c cVar = (c) mapArr[1].get("MakerNote");
        if (cVar != null) {
            f fVar2 = new f(cVar.f10628d);
            fVar2.f10623c = this.f10639h;
            byte[] bArr = G;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.seek(0L);
            byte[] bArr3 = H;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.seek(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.seek(12L);
            }
            y(fVar2, 6);
            c cVar2 = (c) mapArr[7].get("PreviewImageStart");
            c cVar3 = (c) mapArr[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", cVar2);
                mapArr[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = (c) mapArr[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.k(this.f10639h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i4 = iArr[2];
                int i5 = iArr[0];
                if (i4 <= i5 || (i2 = iArr[3]) <= (i3 = iArr[1])) {
                    return;
                }
                int i6 = (i4 - i5) + 1;
                int i7 = (i2 - i3) + 1;
                if (i6 < i7) {
                    int i8 = i6 + i7;
                    i7 = i8 - i7;
                    i6 = i8 - i7;
                }
                c cVarF = c.f(i6, this.f10639h);
                c cVarF2 = c.f(i7, this.f10639h);
                mapArr[0].put("ImageWidth", cVarF);
                mapArr[0].put("ImageLength", cVarF2);
            }
        }
    }

    public final void j(b bVar) throws Throwable {
        if (v) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.f10623c = ByteOrder.BIG_ENDIAN;
        int i2 = bVar.b;
        bVar.a(I.length);
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (z2 && z3) {
                break;
            }
            try {
                int i3 = bVar.readInt();
                int i4 = bVar.readInt();
                int i5 = bVar.b;
                int i6 = i5 + i3 + 4;
                int i7 = i5 - i2;
                if (i7 == 16 && i4 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i4 == 1229278788) {
                    break;
                }
                if (i4 == 1700284774 && !z2) {
                    this.p = i7;
                    byte[] bArr = new byte[i3];
                    bVar.readFully(bArr);
                    int i8 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(i4 >>> 24);
                    crc32.update(i4 >>> 16);
                    crc32.update(i4 >>> 8);
                    crc32.update(i4);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i8) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i8 + ", calculated CRC value: " + crc32.getValue());
                    }
                    x(0, bArr);
                    I();
                    F(new b(bArr));
                    z2 = true;
                } else if (i4 == 1767135348 && !z3) {
                    byte[] bArr2 = J;
                    if (i3 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        bVar.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int i9 = bVar.b - i2;
                            int i10 = i3 - length;
                            byte[] bArr4 = new byte[i10];
                            bVar.readFully(bArr4);
                            this.t = new c(i9, bArr4, 1, i10);
                            z3 = true;
                        }
                    }
                }
                bVar.a(i6 - bVar.b);
            } catch (EOFException e2) {
                throw new IOException("Encountered corrupt PNG file.", e2);
            }
        }
        this.u = z3;
    }

    public final void k(b bVar) throws Throwable {
        boolean z2 = v;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i2 = ByteBuffer.wrap(bArr).getInt();
        int i3 = ByteBuffer.wrap(bArr2).getInt();
        int i4 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i3];
        bVar.a(i2 - bVar.b);
        bVar.readFully(bArr4);
        g(new b(bArr4), i2, 5);
        bVar.a(i4 - bVar.b);
        bVar.f10623c = ByteOrder.BIG_ENDIAN;
        int i5 = bVar.readInt();
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i5);
        }
        for (int i6 = 0; i6 < i5; i6++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == W.f10629a) {
                short s = bVar.readShort();
                short s2 = bVar.readShort();
                c cVarF = c.f(s, this.f10639h);
                c cVarF2 = c.f(s2, this.f10639h);
                HashMap[] mapArr = this.f10637f;
                mapArr[0].put("ImageLength", cVarF);
                mapArr[0].put("ImageWidth", cVarF2);
                if (z2) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s) + ", width: " + ((int) s2));
                    return;
                }
                return;
            }
            bVar.a(unsignedShort2);
        }
    }

    public final void l(f fVar) throws Throwable {
        u(fVar);
        y(fVar, 0);
        H(fVar, 0);
        H(fVar, 5);
        H(fVar, 4);
        I();
        if (this.f10635d == 8) {
            HashMap[] mapArr = this.f10637f;
            c cVar = (c) mapArr[1].get("MakerNote");
            if (cVar != null) {
                f fVar2 = new f(cVar.f10628d);
                fVar2.f10623c = this.f10639h;
                fVar2.a(6);
                y(fVar2, 9);
                c cVar2 = (c) mapArr[9].get("ColorSpace");
                if (cVar2 != null) {
                    mapArr[1].put("ColorSpace", cVar2);
                }
            }
        }
    }

    public final void m(f fVar) throws Throwable {
        if (v) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + fVar);
        }
        l(fVar);
        HashMap[] mapArr = this.f10637f;
        c cVar = (c) mapArr[0].get("JpgFromRaw");
        if (cVar != null) {
            g(new b(cVar.f10628d), (int) cVar.f10627c, 5);
        }
        c cVar2 = (c) mapArr[0].get("ISO");
        c cVar3 = (c) mapArr[1].get("PhotographicSensitivity");
        if (cVar2 == null || cVar3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", cVar2);
    }

    public final boolean n(f fVar) throws IOException {
        byte[] bArr = e0;
        byte[] bArr2 = new byte[bArr.length];
        fVar.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArrCopyOf = new byte[1024];
        int i2 = 0;
        while (true) {
            if (i2 == bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
            }
            int i3 = fVar.f10622a.read(bArrCopyOf, i2, bArrCopyOf.length - i2);
            if (i3 == -1) {
                byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i2);
                this.p = bArr.length;
                x(0, bArrCopyOf2);
                return true;
            }
            i2 += i3;
            fVar.b += i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.content.res.AssetManager$AssetInputStream, java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public final byte[] o() throws Throwable {
        FileDescriptor fileDescriptor;
        ?? fileInputStream;
        ?? r2 = 0;
        r2 = 0;
        if (this.f10640i) {
            ?? fileInputStream2 = this.n;
            try {
                if (fileInputStream2 != 0) {
                    return fileInputStream2;
                }
                try {
                    fileInputStream2 = this.f10634c;
                    if (fileInputStream2 != 0) {
                        try {
                            if (!fileInputStream2.markSupported()) {
                                Log.d("ExifInterface", "Cannot read thumbnail from inputstream without mark/reset support");
                                in.swiggy.android.foodcartcommons.services.c.j(fileInputStream2);
                                return null;
                            }
                            fileInputStream2.reset();
                            fileInputStream = fileInputStream2;
                            fileDescriptor = null;
                            fileInputStream2 = fileInputStream;
                            try {
                                b bVar = new b((InputStream) fileInputStream2);
                                bVar.a(this.f10643l + this.p);
                                byte[] bArr = new byte[this.f10644m];
                                bVar.readFully(bArr);
                                this.n = bArr;
                                in.swiggy.android.foodcartcommons.services.c.j(fileInputStream2);
                                if (fileDescriptor != null) {
                                    in.swiggy.android.foodcartcommons.services.c.i(fileDescriptor);
                                }
                                return bArr;
                            } catch (Exception e2) {
                                e = e2;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            fileDescriptor = null;
                        } catch (Throwable th) {
                            th = th;
                            fileDescriptor = null;
                        }
                    } else {
                        String str = this.f10633a;
                        if (str != null) {
                            fileInputStream = new FileInputStream(str);
                            fileDescriptor = null;
                            fileInputStream2 = fileInputStream;
                            b bVar2 = new b((InputStream) fileInputStream2);
                            bVar2.a(this.f10643l + this.p);
                            byte[] bArr2 = new byte[this.f10644m];
                            bVar2.readFully(bArr2);
                            this.n = bArr2;
                            in.swiggy.android.foodcartcommons.services.c.j(fileInputStream2);
                            if (fileDescriptor != null) {
                                in.swiggy.android.foodcartcommons.services.c.i(fileDescriptor);
                            }
                            return bArr2;
                        }
                        FileDescriptor fileDescriptorDup = Os.dup(this.b);
                        try {
                            Os.lseek(fileDescriptorDup, 0L, OsConstants.SEEK_SET);
                            fileDescriptor = fileDescriptorDup;
                            fileInputStream2 = new FileInputStream(fileDescriptorDup);
                            b bVar3 = new b((InputStream) fileInputStream2);
                            bVar3.a(this.f10643l + this.p);
                            byte[] bArr3 = new byte[this.f10644m];
                            bVar3.readFully(bArr3);
                            this.n = bArr3;
                            in.swiggy.android.foodcartcommons.services.c.j(fileInputStream2);
                            if (fileDescriptor != null) {
                                in.swiggy.android.foodcartcommons.services.c.i(fileDescriptor);
                            }
                            return bArr3;
                        } catch (Exception e4) {
                            e = e4;
                            fileDescriptor = fileDescriptorDup;
                            fileInputStream2 = 0;
                        } catch (Throwable th2) {
                            th = th2;
                            fileDescriptor = fileDescriptorDup;
                        }
                    }
                } catch (Exception e5) {
                    e = e5;
                    fileInputStream2 = 0;
                    fileDescriptor = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileDescriptor = null;
                }
                Log.d("ExifInterface", "Encountered exception while getting thumbnail", e);
                in.swiggy.android.foodcartcommons.services.c.j(fileInputStream2);
                if (fileDescriptor != null) {
                    in.swiggy.android.foodcartcommons.services.c.i(fileDescriptor);
                }
            } catch (Throwable th4) {
                th = th4;
            }
            r2 = fileInputStream2;
            in.swiggy.android.foodcartcommons.services.c.j(r2);
            if (fileDescriptor != null) {
                in.swiggy.android.foodcartcommons.services.c.i(fileDescriptor);
            }
            throw th;
        }
        return null;
    }

    public final void p(b bVar) throws Throwable {
        if (v) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.f10623c = ByteOrder.LITTLE_ENDIAN;
        bVar.a(K.length);
        int i2 = bVar.readInt() + 8;
        byte[] bArr = L;
        bVar.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i3 = bVar.readInt();
                int i4 = length + 8;
                if (Arrays.equals(M, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i3];
                    bVar.readFully(bArrCopyOfRange);
                    byte[] bArr3 = e0;
                    if (in.swiggy.android.foodcartcommons.services.c.e0(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i3);
                    }
                    this.p = i4;
                    x(0, bArrCopyOfRange);
                    F(new b(bArrCopyOfRange));
                    return;
                }
                if (i3 % 2 == 1) {
                    i3++;
                }
                length = i4 + i3;
                if (length == i2) {
                    return;
                }
                if (length > i2) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.a(i3);
            } catch (EOFException e2) {
                throw new IOException("Encountered corrupt WebP file.", e2);
            }
        }
    }

    public final void r(b bVar, HashMap map) throws Throwable {
        c cVar = (c) map.get("JPEGInterchangeFormat");
        c cVar2 = (c) map.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int i2 = cVar.i(this.f10639h);
        int i3 = cVar2.i(this.f10639h);
        if (this.f10635d == 7) {
            i2 += this.q;
        }
        if (i2 > 0 && i3 > 0) {
            this.f10640i = true;
            if (this.f10633a == null && this.f10634c == null && this.b == null) {
                byte[] bArr = new byte[i3];
                bVar.a(i2);
                bVar.readFully(bArr);
                this.n = bArr;
            }
            this.f10643l = i2;
            this.f10644m = i3;
        }
        if (v) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + i2 + ", length: " + i3);
        }
    }

    public final boolean s(HashMap map) {
        c cVar = (c) map.get("ImageLength");
        c cVar2 = (c) map.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.i(this.f10639h) <= 512 && cVar2.i(this.f10639h) <= 512;
    }

    public final void t(InputStream inputStream) {
        boolean z2 = v;
        for (int i2 = 0; i2 < X.length; i2++) {
            try {
                try {
                    this.f10637f[i2] = new HashMap();
                } catch (Throwable th) {
                    a();
                    if (z2) {
                        v();
                    }
                    throw th;
                }
            } catch (IOException | UnsupportedOperationException e2) {
                if (z2) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e2);
                }
                a();
                if (z2) {
                    v();
                    return;
                }
                return;
            }
        }
        boolean z3 = this.f10636e;
        if (!z3) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f10635d = h(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        int i3 = this.f10635d;
        if (i3 == 4 || i3 == 9 || i3 == 13 || i3 == 14) {
            b bVar = new b(inputStream);
            int i4 = this.f10635d;
            if (i4 == 4) {
                g(bVar, 0, 0);
            } else if (i4 == 13) {
                j(bVar);
            } else if (i4 == 9) {
                k(bVar);
            } else if (i4 == 14) {
                p(bVar);
            }
        } else {
            f fVar = new f(inputStream);
            if (!z3) {
                int i5 = this.f10635d;
                if (i5 == 12 || i5 == 15) {
                    f(fVar, i5);
                } else if (i5 == 7) {
                    i(fVar);
                } else if (i5 == 10) {
                    m(fVar);
                } else {
                    l(fVar);
                }
            } else if (!n(fVar)) {
                a();
                if (z2) {
                    v();
                    return;
                }
                return;
            }
            fVar.seek(this.p);
            F(fVar);
        }
        a();
        if (z2) {
            v();
        }
    }

    public final void u(f fVar) throws IOException {
        ByteOrder byteOrderW = w(fVar);
        this.f10639h = byteOrderW;
        fVar.f10623c = byteOrderW;
        int unsignedShort = fVar.readUnsignedShort();
        int i2 = this.f10635d;
        if (i2 != 7 && i2 != 10 && unsignedShort != 42) {
            kotlinx.io.a.r(Integer.toHexString(unsignedShort), "Invalid start code: ");
            return;
        }
        int i3 = fVar.readInt();
        if (i3 < 8) {
            kotlinx.io.a.B(l.i(i3, "Invalid first Ifd offset: "));
            return;
        }
        int i4 = i3 - 8;
        if (i4 > 0) {
            fVar.a(i4);
        }
    }

    public final void v() {
        int i2 = 0;
        while (true) {
            HashMap[] mapArr = this.f10637f;
            if (i2 >= mapArr.length) {
                return;
            }
            StringBuilder sbR = w.r(i2, "The size of tag group[", "]: ");
            sbR.append(mapArr[i2].size());
            Log.d("ExifInterface", sbR.toString());
            for (Map.Entry entry : mapArr[i2].entrySet()) {
                c cVar = (c) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + cVar.toString() + ", tagValue: '" + cVar.j(this.f10639h) + "'");
            }
            i2++;
        }
    }

    public final void x(int i2, byte[] bArr) throws IOException {
        f fVar = new f(bArr);
        u(fVar);
        y(fVar, i2);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0213  */
    /* JADX WARN: Code duplicated, block: B:103:0x0217  */
    /* JADX WARN: Code duplicated, block: B:108:0x0224  */
    /* JADX WARN: Code duplicated, block: B:109:0x0229  */
    /* JADX WARN: Code duplicated, block: B:110:0x0235  */
    /* JADX WARN: Code duplicated, block: B:112:0x023c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0256 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x025e  */
    /* JADX WARN: Code duplicated, block: B:127:0x029c  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:134:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:137:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:139:0x0304  */
    /* JADX WARN: Code duplicated, block: B:148:0x032e  */
    /* JADX WARN: Code duplicated, block: B:175:0x0331 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0150  */
    /* JADX WARN: Code duplicated, block: B:72:0x0159  */
    /* JADX WARN: Code duplicated, block: B:74:0x0161  */
    /* JADX WARN: Code duplicated, block: B:76:0x0167  */
    /* JADX WARN: Code duplicated, block: B:77:0x017c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0183  */
    /* JADX WARN: Code duplicated, block: B:82:0x018d  */
    /* JADX WARN: Code duplicated, block: B:83:0x018f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0193  */
    /* JADX WARN: Code duplicated, block: B:86:0x0196  */
    /* JADX WARN: Code duplicated, block: B:90:0x01da  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:95:0x0209  */
    /* JADX WARN: Code duplicated, block: B:97:0x020c  */
    /* JADX WARN: Code duplicated, block: B:99:0x020f  */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x02a4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0167, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x01ed, please report this as an issue */
    public final void y(f fVar, int i2) throws IOException {
        HashMap[] mapArr;
        long j2;
        long j3;
        boolean z2;
        int i3;
        long j4;
        Integer num;
        HashSet hashSet;
        long j5;
        String str;
        int unsignedShort;
        long j6;
        String strK;
        int i4;
        int i5 = fVar.b;
        int i6 = fVar.f10625e;
        Integer numValueOf = Integer.valueOf(i5);
        HashSet hashSet2 = this.f10638g;
        hashSet2.add(numValueOf);
        short s = fVar.readShort();
        boolean z3 = v;
        if (z3) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s));
        }
        if (s <= 0) {
            return;
        }
        short s2 = 0;
        while (true) {
            mapArr = this.f10637f;
            if (s2 >= s) {
                break;
            }
            int unsignedShort2 = fVar.readUnsignedShort();
            int unsignedShort3 = fVar.readUnsignedShort();
            int i7 = fVar.readInt();
            long j7 = ((long) fVar.b) + 4;
            short s3 = s;
            d dVar = (d) Z[i2].get(Integer.valueOf(unsignedShort2));
            if (z3) {
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i2), Integer.valueOf(unsignedShort2), dVar != null ? dVar.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i7)));
            }
            if (dVar != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = U;
                    if (unsignedShort3 < iArr.length) {
                        int i8 = dVar.f10630c;
                        if (i8 == 7 || unsignedShort3 == 7 || i8 == unsignedShort3 || (i3 = dVar.f10631d) == unsignedShort3 || (((i8 == 4 || i3 == 4) && unsignedShort3 == 3) || (((i8 == 9 || i3 == 9) && unsignedShort3 == 8) || ((i8 == 12 || i3 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = i8;
                            }
                            j2 = j7;
                            j3 = ((long) i7) * ((long) iArr[unsignedShort3]);
                            if (j3 < 0 || j3 > 2147483647L) {
                                if (z3 != 0) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i7);
                                }
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        } else if (z3 != 0) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + T[unsignedShort3] + ") is unexpected for tag: " + dVar.b);
                        }
                    }
                    if (z2) {
                        j4 = j2;
                        if (j3 > 4) {
                            i4 = fVar.readInt();
                            if (z3 != 0) {
                                Log.d("ExifInterface", "seek to data offset: " + i4);
                            }
                            if (this.f10635d == 7) {
                                if ("MakerNote".equals(dVar.b)) {
                                    this.q = i4;
                                } else if (i2 != 6 && "ThumbnailImage".equals(dVar.b)) {
                                    this.r = i4;
                                    this.s = i7;
                                    c cVarF = c.f(6, this.f10639h);
                                    c cVarC = c.c(this.r, this.f10639h);
                                    c cVarC2 = c.c(this.s, this.f10639h);
                                    mapArr[4].put("Compression", cVarF);
                                    mapArr[4].put("JPEGInterchangeFormat", cVarC);
                                    mapArr[4].put("JPEGInterchangeFormatLength", cVarC2);
                                }
                            }
                            fVar.seek(i4);
                        } else {
                            j4 = j4;
                            unsignedShort2 = unsignedShort2;
                            dVar = dVar;
                        }
                        num = (Integer) c0.get(Integer.valueOf(unsignedShort2));
                        if (z3 != 0) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j3);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    j6 = ((long) fVar.readInt()) & 4294967295L;
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = fVar.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = fVar.readInt();
                                } else {
                                    j6 = -1;
                                }
                                if (z3 != 0) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j6), dVar.b));
                                }
                                if (j6 > 0 || (i6 != -1 && j6 >= i6)) {
                                    hashSet = hashSet2;
                                    if (z3 != 0) {
                                        strK = l.k(j6, "Skip jump into the IFD since its offset is invalid: ");
                                        if (i6 != -1) {
                                            strK = strK + " (total length: " + i6 + ")";
                                        }
                                        Log.d("ExifInterface", strK);
                                    }
                                } else {
                                    hashSet = hashSet2;
                                    if (!hashSet.contains(Integer.valueOf((int) j6))) {
                                        fVar.seek(j6);
                                        y(fVar, num.intValue());
                                    } else if (z3 != 0) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j6 + ")");
                                    }
                                }
                                fVar.seek(j4);
                            } else {
                                unsignedShort = fVar.readUnsignedShort();
                            }
                            j6 = unsignedShort;
                            if (z3 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j6), dVar.b));
                            }
                            if (j6 > 0) {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strK = l.k(j6, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i6 != -1) {
                                        strK = strK + " (total length: " + i6 + ")";
                                    }
                                    Log.d("ExifInterface", strK);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strK = l.k(j6, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i6 != -1) {
                                        strK = strK + " (total length: " + i6 + ")";
                                    }
                                    Log.d("ExifInterface", strK);
                                }
                            }
                            fVar.seek(j4);
                        } else {
                            hashSet = hashSet2;
                            j5 = j4;
                            int i9 = fVar.b + this.p;
                            byte[] bArr = new byte[(int) j3];
                            fVar.readFully(bArr);
                            c cVar = new c(i9, bArr, unsignedShort3, i7);
                            HashMap map = mapArr[i2];
                            str = dVar.b;
                            map.put(str, cVar);
                            if ("DNGVersion".equals(str)) {
                                this.f10635d = 3;
                            }
                            if (((!"Make".equals(str) || "Model".equals(str)) && cVar.j(this.f10639h).contains("PENTAX")) || ("Compression".equals(str) && cVar.i(this.f10639h) == 65535)) {
                                this.f10635d = 8;
                            }
                            if (fVar.b != j5) {
                                fVar.seek(j5);
                            }
                        }
                    } else {
                        fVar.seek(j2);
                        hashSet = hashSet2;
                    }
                    s2 = (short) (s2 + 1);
                    hashSet2 = hashSet;
                    s = s3;
                    z3 = z3;
                }
                j2 = j7;
                if (z3 != 0) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j3 = 0;
                z2 = false;
                if (z2) {
                    fVar.seek(j2);
                    hashSet = hashSet2;
                } else {
                    j4 = j2;
                    if (j3 > 4) {
                        i4 = fVar.readInt();
                        if (z3 != 0) {
                            Log.d("ExifInterface", "seek to data offset: " + i4);
                        }
                        if (this.f10635d == 7) {
                            if ("MakerNote".equals(dVar.b)) {
                                this.q = i4;
                            } else if (i2 != 6) {
                            }
                        }
                        fVar.seek(i4);
                    } else {
                        j4 = j4;
                        unsignedShort2 = unsignedShort2;
                        dVar = dVar;
                    }
                    num = (Integer) c0.get(Integer.valueOf(unsignedShort2));
                    if (z3 != 0) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j3);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                j6 = ((long) fVar.readInt()) & 4294967295L;
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = fVar.readInt();
                            } else {
                                unsignedShort = fVar.readShort();
                            }
                            if (z3 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j6), dVar.b));
                            }
                            if (j6 > 0) {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strK = l.k(j6, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i6 != -1) {
                                        strK = strK + " (total length: " + i6 + ")";
                                    }
                                    Log.d("ExifInterface", strK);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strK = l.k(j6, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i6 != -1) {
                                        strK = strK + " (total length: " + i6 + ")";
                                    }
                                    Log.d("ExifInterface", strK);
                                }
                            }
                            fVar.seek(j4);
                        } else {
                            unsignedShort = fVar.readUnsignedShort();
                        }
                        j6 = unsignedShort;
                        if (z3 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j6), dVar.b));
                        }
                        if (j6 > 0) {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strK = l.k(j6, "Skip jump into the IFD since its offset is invalid: ");
                                if (i6 != -1) {
                                    strK = strK + " (total length: " + i6 + ")";
                                }
                                Log.d("ExifInterface", strK);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strK = l.k(j6, "Skip jump into the IFD since its offset is invalid: ");
                                if (i6 != -1) {
                                    strK = strK + " (total length: " + i6 + ")";
                                }
                                Log.d("ExifInterface", strK);
                            }
                        }
                        fVar.seek(j4);
                    } else {
                        hashSet = hashSet2;
                        j5 = j4;
                        int i10 = fVar.b + this.p;
                        byte[] bArr2 = new byte[(int) j3];
                        fVar.readFully(bArr2);
                        c cVar2 = new c(i10, bArr2, unsignedShort3, i7);
                        HashMap map2 = mapArr[i2];
                        str = dVar.b;
                        map2.put(str, cVar2);
                        if ("DNGVersion".equals(str)) {
                            this.f10635d = 3;
                        }
                        if (!"Make".equals(str)) {
                        }
                        this.f10635d = 8;
                        if (fVar.b != j5) {
                            fVar.seek(j5);
                        }
                    }
                }
                s2 = (short) (s2 + 1);
                hashSet2 = hashSet;
                s = s3;
                z3 = z3;
            } else if (z3) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            j2 = j7;
            j3 = 0;
            z2 = false;
            if (z2) {
                fVar.seek(j2);
                hashSet = hashSet2;
            } else {
                j4 = j2;
                if (j3 > 4) {
                    i4 = fVar.readInt();
                    if (z3 != 0) {
                        Log.d("ExifInterface", "seek to data offset: " + i4);
                    }
                    if (this.f10635d == 7) {
                        if ("MakerNote".equals(dVar.b)) {
                            this.q = i4;
                        } else if (i2 != 6) {
                        }
                    }
                    fVar.seek(i4);
                } else {
                    j4 = j4;
                    unsignedShort2 = unsignedShort2;
                    dVar = dVar;
                }
                num = (Integer) c0.get(Integer.valueOf(unsignedShort2));
                if (z3 != 0) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j3);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j6 = ((long) fVar.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = fVar.readInt();
                        } else {
                            unsignedShort = fVar.readShort();
                        }
                        if (z3 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j6), dVar.b));
                        }
                        if (j6 > 0) {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strK = l.k(j6, "Skip jump into the IFD since its offset is invalid: ");
                                if (i6 != -1) {
                                    strK = strK + " (total length: " + i6 + ")";
                                }
                                Log.d("ExifInterface", strK);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strK = l.k(j6, "Skip jump into the IFD since its offset is invalid: ");
                                if (i6 != -1) {
                                    strK = strK + " (total length: " + i6 + ")";
                                }
                                Log.d("ExifInterface", strK);
                            }
                        }
                        fVar.seek(j4);
                    } else {
                        unsignedShort = fVar.readUnsignedShort();
                    }
                    j6 = unsignedShort;
                    if (z3 != 0) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j6), dVar.b));
                    }
                    if (j6 > 0) {
                        hashSet = hashSet2;
                        if (z3 != 0) {
                            strK = l.k(j6, "Skip jump into the IFD since its offset is invalid: ");
                            if (i6 != -1) {
                                strK = strK + " (total length: " + i6 + ")";
                            }
                            Log.d("ExifInterface", strK);
                        }
                    } else {
                        hashSet = hashSet2;
                        if (z3 != 0) {
                            strK = l.k(j6, "Skip jump into the IFD since its offset is invalid: ");
                            if (i6 != -1) {
                                strK = strK + " (total length: " + i6 + ")";
                            }
                            Log.d("ExifInterface", strK);
                        }
                    }
                    fVar.seek(j4);
                } else {
                    hashSet = hashSet2;
                    j5 = j4;
                    int i11 = fVar.b + this.p;
                    byte[] bArr3 = new byte[(int) j3];
                    fVar.readFully(bArr3);
                    c cVar3 = new c(i11, bArr3, unsignedShort3, i7);
                    HashMap map3 = mapArr[i2];
                    str = dVar.b;
                    map3.put(str, cVar3);
                    if ("DNGVersion".equals(str)) {
                        this.f10635d = 3;
                    }
                    if (!"Make".equals(str)) {
                    }
                    this.f10635d = 8;
                    if (fVar.b != j5) {
                        fVar.seek(j5);
                    }
                }
            }
            s2 = (short) (s2 + 1);
            hashSet2 = hashSet;
            s = s3;
            z3 = z3;
        }
        HashSet hashSet3 = hashSet2;
        boolean z4 = z3;
        int i12 = fVar.readInt();
        if (z4) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i12)));
        }
        long j8 = i12;
        if (j8 <= 0) {
            if (z4) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i12);
                return;
            }
            return;
        }
        if (hashSet3.contains(Integer.valueOf(i12))) {
            if (z4) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i12);
                return;
            }
            return;
        }
        fVar.seek(j8);
        if (mapArr[4].isEmpty()) {
            y(fVar, 4);
        } else if (mapArr[5].isEmpty()) {
            y(fVar, 5);
        }
    }

    public final void z(String str) {
        for (int i2 = 0; i2 < X.length; i2++) {
            this.f10637f[i2].remove(str);
        }
    }

    public g(InputStream inputStream) throws IOException {
        d[][] dVarArr = X;
        this.f10637f = new HashMap[dVarArr.length];
        this.f10638g = new HashSet(dVarArr.length);
        this.f10639h = ByteOrder.BIG_ENDIAN;
        this.f10633a = null;
        this.f10636e = false;
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.f10634c = (AssetManager.AssetInputStream) inputStream;
            this.b = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.f10634c = null;
                this.b = fileInputStream.getFD();
            } catch (Exception unused) {
                if (v) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
                this.f10634c = null;
                this.b = null;
            }
        } else {
            this.f10634c = null;
            this.b = null;
        }
        t(inputStream);
    }
}
