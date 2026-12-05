package androidx.camera.core.impl.utils;

import android.location.Location;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.w;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public static final e b = new e(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f1572c = new e(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f1573d = new e(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List f1574e = Arrays.asList("ImageWidth", "ImageLength", "BitsPerSample", "Compression", "PhotometricInterpretation", "Orientation", "SamplesPerPixel", "PlanarConfiguration", "YCbCrSubSampling", "YCbCrPositioning", "XResolution", "YResolution", "ResolutionUnit", "StripOffsets", "RowsPerStrip", "StripByteCounts", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "TransferFunction", "WhitePoint", "PrimaryChromaticities", "YCbCrCoefficients", "ReferenceBlackWhite", "DateTime", "ImageDescription", "Make", "Model", "Software", "Artist", "Copyright", "ExifVersion", "FlashpixVersion", "ColorSpace", "Gamma", "PixelXDimension", "PixelYDimension", "ComponentsConfiguration", "CompressedBitsPerPixel", "MakerNote", "UserComment", "RelatedSoundFile", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "SubjectArea", "FocalLength", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "SubjectLocation", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation", "DNGVersion", "DefaultCropSize", "ThumbnailImage", "PreviewImageStart", "PreviewImageLength", "AspectFrame", "SensorBottomBorder", "SensorLeftBorder", "SensorRightBorder", "SensorTopBorder", "ISO", "JpgFromRaw", "Xmp", "NewSubfileType", "SubfileType");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List f1575f = Arrays.asList("ImageWidth", "ImageLength", "PixelXDimension", "PixelYDimension", "Compression", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.exifinterface.media.g f1576a;

    public f(androidx.exifinterface.media.g gVar) {
        this.f1576a = gVar;
    }

    public final void a(f fVar) {
        androidx.exifinterface.media.g gVar = fVar.f1576a;
        ArrayList<String> arrayList = new ArrayList(f1574e);
        arrayList.removeAll(f1575f);
        for (String str : arrayList) {
            String strC = this.f1576a.c(str);
            String strC2 = gVar.c(str);
            if (strC != null && !strC.equals(strC2)) {
                gVar.E(str, strC);
            }
        }
    }

    public final int b() {
        switch (this.f1576a.d(0, "Orientation")) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    public final void c(int i2) {
        int i3 = i2 % 90;
        androidx.exifinterface.media.g gVar = this.f1576a;
        if (i3 != 0) {
            Locale locale = Locale.US;
            in.swiggy.android.instamart_widgets.di.b.h0("f", "Can only rotate in right angles (eg. 0, 90, 180, 270). " + i2 + " is unsupported.");
            gVar.E("Orientation", String.valueOf(0));
            return;
        }
        int i4 = i2 % 360;
        int iD = gVar.d(0, "Orientation");
        while (i4 < 0) {
            i4 += 90;
            switch (iD) {
                case 2:
                    iD = 5;
                    break;
                case 3:
                case 8:
                    iD = 6;
                    break;
                case 4:
                    iD = 7;
                    break;
                case 5:
                    iD = 4;
                    break;
                case 6:
                    iD = 1;
                    break;
                case 7:
                    iD = 2;
                    break;
                default:
                    iD = 8;
                    break;
            }
        }
        while (i4 > 0) {
            i4 -= 90;
            switch (iD) {
                case 2:
                    iD = 7;
                    break;
                case 3:
                    iD = 8;
                    break;
                case 4:
                    iD = 5;
                    break;
                case 5:
                    iD = 2;
                    break;
                case 6:
                    iD = 3;
                    break;
                case 7:
                    iD = 4;
                    break;
                case 8:
                    iD = 1;
                    break;
                default:
                    iD = 6;
                    break;
            }
        }
        gVar.E("Orientation", String.valueOf(iD));
    }

    /* JADX WARN: Code duplicated, block: B:103:0x017f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0127 A[Catch: all -> 0x0130, Exception -> 0x0133, TryCatch #16 {Exception -> 0x0133, all -> 0x0130, blocks: (B:81:0x0123, B:83:0x0127, B:90:0x0145, B:89:0x0136), top: B:140:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0136 A[Catch: all -> 0x0130, Exception -> 0x0133, TryCatch #16 {Exception -> 0x0133, all -> 0x0130, blocks: (B:81:0x0123, B:83:0x0127, B:90:0x0145, B:89:0x0136), top: B:140:0x0123 }] */
    public final void d() throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream2;
        FileInputStream fileInputStream2;
        FileOutputStream fileOutputStream3;
        Object obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        e eVar = f1573d;
        String str = ((SimpleDateFormat) eVar.get()).format(new Date(jCurrentTimeMillis));
        androidx.exifinterface.media.g gVar = this.f1576a;
        gVar.E("DateTime", str);
        try {
            gVar.E("SubSecTime", Long.toString(jCurrentTimeMillis - ((SimpleDateFormat) eVar.get()).parse(str).getTime()));
        } catch (ParseException unused) {
        }
        int i2 = gVar.f10635d;
        if (i2 != 4 && i2 != 13 && i2 != 14) {
            kotlinx.io.a.B("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
            return;
        }
        if (gVar.b == null && gVar.f10633a == null) {
            kotlinx.io.a.B("ExifInterface does not support saving attributes for the current input.");
            return;
        }
        if (gVar.f10640i && gVar.f10641j && !gVar.f10642k) {
            kotlinx.io.a.B("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
            return;
        }
        int i3 = gVar.o;
        Closeable closeable = null;
        gVar.n = (i3 == 6 || i3 == 7) ? gVar.o() : null;
        try {
            File fileCreateTempFile = File.createTempFile("temp", "tmp");
            if (gVar.f10633a != null) {
                fileInputStream = new FileInputStream(gVar.f10633a);
            } else {
                Os.lseek(gVar.b, 0L, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(gVar.b);
            }
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    in.swiggy.android.foodcartcommons.services.c.o(fileInputStream, fileOutputStream);
                    in.swiggy.android.foodcartcommons.services.c.j(fileInputStream);
                    in.swiggy.android.foodcartcommons.services.c.j(fileOutputStream);
                    try {
                        try {
                            try {
                                FileInputStream fileInputStream3 = new FileInputStream(fileCreateTempFile);
                                try {
                                    if (gVar.f10633a != null) {
                                        fileOutputStream2 = new FileOutputStream(gVar.f10633a);
                                    } else {
                                        Os.lseek(gVar.b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream2 = new FileOutputStream(gVar.b);
                                    }
                                    try {
                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream3);
                                        try {
                                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                                            try {
                                                int i4 = gVar.f10635d;
                                                if (i4 == 4) {
                                                    gVar.B(bufferedInputStream, bufferedOutputStream);
                                                } else if (i4 == 13) {
                                                    gVar.C(bufferedInputStream, bufferedOutputStream);
                                                } else if (i4 == 14) {
                                                    gVar.D(bufferedInputStream, bufferedOutputStream);
                                                }
                                                in.swiggy.android.foodcartcommons.services.c.j(bufferedInputStream);
                                                in.swiggy.android.foodcartcommons.services.c.j(bufferedOutputStream);
                                                fileCreateTempFile.delete();
                                                gVar.n = null;
                                            } catch (Exception e2) {
                                                e = e2;
                                                closeable = fileInputStream3;
                                                try {
                                                    try {
                                                        fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                                        try {
                                                            if (gVar.f10633a != null) {
                                                                fileOutputStream3 = new FileOutputStream(gVar.f10633a);
                                                            } else {
                                                                Os.lseek(gVar.b, 0L, OsConstants.SEEK_SET);
                                                                fileOutputStream3 = new FileOutputStream(gVar.b);
                                                            }
                                                            fileOutputStream2 = fileOutputStream3;
                                                            in.swiggy.android.foodcartcommons.services.c.o(fileInputStream2, fileOutputStream2);
                                                            in.swiggy.android.foodcartcommons.services.c.j(fileInputStream2);
                                                            in.swiggy.android.foodcartcommons.services.c.j(fileOutputStream2);
                                                            throw new IOException("Failed to save new file", e);
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            closeable = fileInputStream2;
                                                            throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e);
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            closeable = fileInputStream2;
                                                            in.swiggy.android.foodcartcommons.services.c.j(closeable);
                                                            in.swiggy.android.foodcartcommons.services.c.j(fileOutputStream2);
                                                            throw th;
                                                        }
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                }
                                            }
                                        } catch (Exception e5) {
                                            e = e5;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            closeable = bufferedInputStream;
                                            in.swiggy.android.foodcartcommons.services.c.j(closeable);
                                            in.swiggy.android.foodcartcommons.services.c.j(0);
                                            if (0 == 0) {
                                                fileCreateTempFile.delete();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        obj = null;
                                        closeable = fileInputStream3;
                                        fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                        if (gVar.f10633a != null) {
                                            fileOutputStream3 = new FileOutputStream(gVar.f10633a);
                                        } else {
                                            Os.lseek(gVar.b, 0L, OsConstants.SEEK_SET);
                                            fileOutputStream3 = new FileOutputStream(gVar.b);
                                        }
                                        fileOutputStream2 = fileOutputStream3;
                                        in.swiggy.android.foodcartcommons.services.c.o(fileInputStream2, fileOutputStream2);
                                        in.swiggy.android.foodcartcommons.services.c.j(fileInputStream2);
                                        in.swiggy.android.foodcartcommons.services.c.j(fileOutputStream2);
                                        throw new IOException("Failed to save new file", e);
                                    }
                                } catch (Exception e7) {
                                    e = e7;
                                    fileOutputStream2 = null;
                                    obj = null;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                in.swiggy.android.foodcartcommons.services.c.j(closeable);
                                in.swiggy.android.foodcartcommons.services.c.j(0);
                                if (0 == 0) {
                                    fileCreateTempFile.delete();
                                }
                                throw th;
                            }
                        } catch (Exception e8) {
                            e = e8;
                            fileOutputStream2 = null;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Exception e9) {
                    e = e9;
                    closeable = fileInputStream;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th6) {
                        th = th6;
                        in.swiggy.android.foodcartcommons.services.c.j(closeable);
                        in.swiggy.android.foodcartcommons.services.c.j(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    closeable = fileInputStream;
                    in.swiggy.android.foodcartcommons.services.c.j(closeable);
                    in.swiggy.android.foodcartcommons.services.c.j(fileOutputStream);
                    throw th;
                }
            } catch (Exception e10) {
                e = e10;
                fileOutputStream = null;
            } catch (Throwable th8) {
                th = th8;
                fileOutputStream = null;
            }
        } catch (Exception e11) {
            e = e11;
            fileOutputStream = null;
        } catch (Throwable th9) {
            th = th9;
            fileOutputStream = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:108:0x01f6 A[Catch: NumberFormatException -> 0x01fd, TRY_LEAVE, TryCatch #2 {NumberFormatException -> 0x01fd, blocks: (B:105:0x01ec, B:108:0x01f6), top: B:124:0x01ec }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x01ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:54:0x0115 A[Catch: ParseException -> 0x010e, TRY_ENTER, TryCatch #5 {ParseException -> 0x010e, blocks: (B:54:0x0115, B:57:0x012a), top: B:130:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0128 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x012a A[Catch: ParseException -> 0x010e, TRY_LEAVE, TryCatch #5 {ParseException -> 0x010e, blocks: (B:54:0x0115, B:57:0x012a), top: B:130:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x013b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0153  */
    /* JADX WARN: Code duplicated, block: B:63:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x015b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0160  */
    /* JADX WARN: Code duplicated, block: B:69:0x0179  */
    /* JADX WARN: Code duplicated, block: B:72:0x0180  */
    /* JADX WARN: Code duplicated, block: B:74:0x018d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0191  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01af  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:99:0x01dd  */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01ac, code lost:
    
        if (r3.equals("M") != false) goto L83;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        double[] dArr;
        androidx.exifinterface.media.c cVarE;
        double dH;
        boolean z;
        double d2;
        androidx.exifinterface.media.c cVarE2;
        double dH2;
        String strC;
        boolean z2;
        String strC2;
        String strC3;
        e eVar;
        long j2;
        Boolean bool;
        long time;
        String str;
        Location location;
        Location location2;
        int iHashCode;
        String strC4;
        long time2;
        String strC5;
        long j3;
        boolean z3;
        Locale locale = Locale.ENGLISH;
        androidx.exifinterface.media.g gVar = this.f1576a;
        char c2 = 0;
        Integer numValueOf = Integer.valueOf(gVar.d(0, "ImageWidth"));
        Integer numValueOf2 = Integer.valueOf(gVar.d(0, "ImageLength"));
        Integer numValueOf3 = Integer.valueOf(b());
        int iD = gVar.d(0, "Orientation");
        Boolean boolValueOf = Boolean.valueOf(iD == 4 || iD == 5 || iD == 7);
        Boolean boolValueOf2 = Boolean.valueOf(gVar.d(0, "Orientation") == 2);
        String strC6 = gVar.c("GPSProcessingMethod");
        String strC7 = gVar.c("GPSLatitude");
        String strC8 = gVar.c("GPSLatitudeRef");
        String strC9 = gVar.c("GPSLongitude");
        String strC10 = gVar.c("GPSLongitudeRef");
        if (strC7 != null && strC8 != null && strC9 != null && strC10 != null) {
            try {
                dArr = new double[]{androidx.exifinterface.media.g.b(strC7, strC8), androidx.exifinterface.media.g.b(strC9, strC10)};
                c2 = 0;
            } catch (IllegalArgumentException unused) {
                StringBuilder sbW = w.w("latValue=", strC7, ", latRef=", strC8, ", lngValue=");
                sbW.append(strC9);
                sbW.append(", lngRef=");
                sbW.append(strC10);
                Log.w("ExifInterface", "Latitude/longitude values are not parsable. ".concat(sbW.toString()));
                dArr = null;
            }
            cVarE = gVar.e("GPSAltitude");
            if (cVarE == null) {
                dH = -1.0d;
            } else {
                try {
                    dH = cVarE.h(gVar.f10639h);
                } catch (NumberFormatException unused2) {
                    dH = -1.0d;
                }
            }
            int i2 = -1;
            int iD2 = gVar.d(-1, "GPSAltitudeRef");
            if (dH >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || iD2 < 0) {
                z = true;
                d2 = 0.0d;
            } else {
                if (iD2 == 1) {
                    z3 = true;
                } else {
                    i2 = 1;
                    z3 = true;
                }
                d2 = dH * ((double) i2);
                z = z3;
            }
            cVarE2 = gVar.e("GPSSpeed");
            if (cVarE2 == null) {
                dH2 = 0.0d;
            } else {
                try {
                    dH2 = cVarE2.h(gVar.f10639h);
                } catch (NumberFormatException unused3) {
                    dH2 = 0.0d;
                }
            }
            strC = gVar.c("GPSSpeedRef");
            z2 = z;
            if (strC == null) {
                strC = "K";
            }
            strC2 = gVar.c("GPSDateStamp");
            strC3 = gVar.c("GPSTimeStamp");
            eVar = f1573d;
            j2 = -1;
            if (strC2 == null || strC3 != null) {
                try {
                    if (strC3 == null) {
                        time = ((SimpleDateFormat) b.get()).parse(strC2).getTime();
                    } else if (strC2 == null) {
                        time = ((SimpleDateFormat) f1572c.get()).parse(strC3).getTime();
                    } else {
                        bool = boolValueOf2;
                        try {
                            time = ((SimpleDateFormat) eVar.get()).parse(w.m(strC2, " ", strC3)).getTime();
                        } catch (ParseException unused4) {
                            time = -1;
                        }
                    }
                    bool = boolValueOf2;
                } catch (ParseException unused5) {
                    bool = boolValueOf2;
                }
            } else {
                bool = boolValueOf2;
                time = -1;
            }
            if (dArr == null) {
                location2 = null;
            } else {
                if (strC6 == 0) {
                    str = "f";
                } else {
                    str = strC6;
                }
                double[] dArr2 = dArr;
                location = new Location(str);
                location.setLatitude(dArr2[c2]);
                location.setLongitude(dArr2[z2 ? 1 : 0]);
                if (d2 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    location.setAltitude(d2);
                }
                if (dH2 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    iHashCode = strC.hashCode();
                    if (iHashCode != 75) {
                        strC.equals("K");
                    } else if (iHashCode != 77) {
                        double d3 = (iHashCode != 78 && strC.equals("N")) ? 1.15078d : 0.621371d;
                        dH2 *= d3;
                        location.setSpeed((float) (dH2 / 2.23694d));
                    }
                    dH2 *= d3;
                    location.setSpeed((float) (dH2 / 2.23694d));
                }
                if (time != -1) {
                    location.setTime(time);
                }
                location2 = location;
            }
            strC4 = gVar.c("DateTimeOriginal");
            if (strC4 == null) {
                time2 = -1;
            } else {
                try {
                    time2 = ((SimpleDateFormat) eVar.get()).parse(strC4).getTime();
                } catch (ParseException unused6) {
                    time2 = -1;
                }
            }
            if (time2 != -1) {
                strC5 = gVar.c("SubSecTimeOriginal");
                if (strC5 != null) {
                    try {
                        j3 = Long.parseLong(strC5);
                        while (j3 > 1000) {
                            j3 /= 10;
                        }
                        j2 = time2 + j3;
                    } catch (NumberFormatException unused7) {
                        j2 = time2;
                    }
                } else {
                    j2 = time2;
                }
            }
            return String.format(locale, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", numValueOf, numValueOf2, numValueOf3, boolValueOf, bool, location2, Long.valueOf(j2), gVar.c("ImageDescription"));
        }
        dArr = null;
        cVarE = gVar.e("GPSAltitude");
        if (cVarE == null) {
            dH = -1.0d;
        } else {
            dH = cVarE.h(gVar.f10639h);
        }
        int i3 = -1;
        int iD3 = gVar.d(-1, "GPSAltitudeRef");
        if (dH >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            z = true;
            d2 = 0.0d;
        } else {
            z = true;
            d2 = 0.0d;
        }
        cVarE2 = gVar.e("GPSSpeed");
        if (cVarE2 == null) {
            dH2 = 0.0d;
        } else {
            dH2 = cVarE2.h(gVar.f10639h);
        }
        strC = gVar.c("GPSSpeedRef");
        z2 = z;
        if (strC == null) {
            strC = "K";
        }
        strC2 = gVar.c("GPSDateStamp");
        strC3 = gVar.c("GPSTimeStamp");
        eVar = f1573d;
        j2 = -1;
        if (strC2 == null) {
            if (strC3 == null) {
                time = ((SimpleDateFormat) b.get()).parse(strC2).getTime();
            } else if (strC2 == null) {
                time = ((SimpleDateFormat) f1572c.get()).parse(strC3).getTime();
            } else {
                bool = boolValueOf2;
                time = ((SimpleDateFormat) eVar.get()).parse(w.m(strC2, " ", strC3)).getTime();
            }
            bool = boolValueOf2;
        } else {
            if (strC3 == null) {
                time = ((SimpleDateFormat) b.get()).parse(strC2).getTime();
            } else if (strC2 == null) {
                time = ((SimpleDateFormat) f1572c.get()).parse(strC3).getTime();
            } else {
                bool = boolValueOf2;
                time = ((SimpleDateFormat) eVar.get()).parse(w.m(strC2, " ", strC3)).getTime();
            }
            bool = boolValueOf2;
        }
        if (dArr == null) {
            location2 = null;
        } else {
            if (strC6 == 0) {
                str = "f";
            } else {
                str = strC6;
            }
            double[] dArr3 = dArr;
            location = new Location(str);
            location.setLatitude(dArr3[c2]);
            location.setLongitude(dArr3[z2 ? 1 : 0]);
            if (d2 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                location.setAltitude(d2);
            }
            if (dH2 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                iHashCode = strC.hashCode();
                if (iHashCode != 75) {
                    strC.equals("K");
                } else if (iHashCode != 77) {
                    if (iHashCode != 78) {
                    }
                    dH2 *= d3;
                    location.setSpeed((float) (dH2 / 2.23694d));
                }
                dH2 *= d3;
                location.setSpeed((float) (dH2 / 2.23694d));
            }
            if (time != -1) {
                location.setTime(time);
            }
            location2 = location;
        }
        strC4 = gVar.c("DateTimeOriginal");
        if (strC4 == null) {
            time2 = -1;
        } else {
            time2 = ((SimpleDateFormat) eVar.get()).parse(strC4).getTime();
        }
        if (time2 != -1) {
            strC5 = gVar.c("SubSecTimeOriginal");
            if (strC5 != null) {
                j3 = Long.parseLong(strC5);
                while (j3 > 1000) {
                    j3 /= 10;
                }
                j2 = time2 + j3;
            } else {
                j2 = time2;
            }
        }
        return String.format(locale, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", numValueOf, numValueOf2, numValueOf3, boolValueOf, bool, location2, Long.valueOf(j2), gVar.c("ImageDescription"));
    }
}
