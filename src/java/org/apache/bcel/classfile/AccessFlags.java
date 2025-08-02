/*
 * Copyright  2000-2004 The Apache Software Foundation
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 *
 */
package org.apache.bcel.classfile;

import org.checkerframework.dataflow.qual.Pure;
import org.checkerframework.dataflow.qual.Impure;
import org.checkerframework.dataflow.qual.SideEffectFree;
import org.apache.bcel.Constants;

/**
 * Super class for all objects that have modifiers like private, final, ...
 * I.e. classes, fields, and methods.
 *
 * @version $Id$
 * @author  <A HREF="mailto:m.dahm@gmx.de">M. Dahm</A>
 */
public abstract class AccessFlags implements java.io.Serializable {

    protected int access_flags;


    @SideEffectFree
    public AccessFlags() {
    }


    /**
     * @param a inital access flags
     */
    @SideEffectFree
    public AccessFlags(int a) {
        access_flags = a;
    }


    /** 
     * @return Access flags of the object aka. "modifiers".
     */
    @Pure
    public final int getAccessFlags() {
        return access_flags;
    }


    /** 
     * @return Access flags of the object aka. "modifiers".
     */
    @Pure
    public final int getModifiers() {
        return access_flags;
    }


    /** Set access flags aka "modifiers".
     * @param access_flags Access flags of the object. 
     */
    @Impure
    public final void setAccessFlags( int access_flags ) {
        this.access_flags = access_flags;
    }


    /** Set access flags aka "modifiers".
     * @param access_flags Access flags of the object. 
     */
    @Impure
    public final void setModifiers( int access_flags ) {
        setAccessFlags(access_flags);
    }


    @Impure
    private final void setFlag( int flag, boolean set ) {
        if ((access_flags & flag) != 0) { // Flag is set already
            if (!set) {
                access_flags ^= flag;
            }
        } else { // Flag not set
            if (set) {
                access_flags |= flag;
            }
        }
    }


    @Impure
    public final void isPublic( boolean flag ) {
        setFlag(Constants.ACC_PUBLIC, flag);
    }


    @Pure
    public final boolean isPublic() {
        return (access_flags & Constants.ACC_PUBLIC) != 0;
    }


    @Impure
    public final void isPrivate( boolean flag ) {
        setFlag(Constants.ACC_PRIVATE, flag);
    }


    @Pure
    public final boolean isPrivate() {
        return (access_flags & Constants.ACC_PRIVATE) != 0;
    }


    @Impure
    public final void isProtected( boolean flag ) {
        setFlag(Constants.ACC_PROTECTED, flag);
    }


    @Pure
    public final boolean isProtected() {
        return (access_flags & Constants.ACC_PROTECTED) != 0;
    }


    @Impure
    public final void isStatic( boolean flag ) {
        setFlag(Constants.ACC_STATIC, flag);
    }


    @Pure
    public final boolean isStatic() {
        return (access_flags & Constants.ACC_STATIC) != 0;
    }


    @Impure
    public final void isFinal( boolean flag ) {
        setFlag(Constants.ACC_FINAL, flag);
    }


    @Pure
    public final boolean isFinal() {
        return (access_flags & Constants.ACC_FINAL) != 0;
    }


    @Impure
    public final void isSynchronized( boolean flag ) {
        setFlag(Constants.ACC_SYNCHRONIZED, flag);
    }


    @Pure
    public final boolean isSynchronized() {
        return (access_flags & Constants.ACC_SYNCHRONIZED) != 0;
    }


    @Impure
    public final void isVolatile( boolean flag ) {
        setFlag(Constants.ACC_VOLATILE, flag);
    }


    @Pure
    public final boolean isVolatile() {
        return (access_flags & Constants.ACC_VOLATILE) != 0;
    }


    @Impure
    public final void isTransient( boolean flag ) {
        setFlag(Constants.ACC_TRANSIENT, flag);
    }


    @Pure
    public final boolean isTransient() {
        return (access_flags & Constants.ACC_TRANSIENT) != 0;
    }


    @Impure
    public final void isNative( boolean flag ) {
        setFlag(Constants.ACC_NATIVE, flag);
    }


    @Pure
    public final boolean isNative() {
        return (access_flags & Constants.ACC_NATIVE) != 0;
    }


    @Impure
    public final void isInterface( boolean flag ) {
        setFlag(Constants.ACC_INTERFACE, flag);
    }


    @Pure
    public final boolean isInterface() {
        return (access_flags & Constants.ACC_INTERFACE) != 0;
    }


    @Impure
    public final void isAbstract( boolean flag ) {
        setFlag(Constants.ACC_ABSTRACT, flag);
    }


    @Pure
    public final boolean isAbstract() {
        return (access_flags & Constants.ACC_ABSTRACT) != 0;
    }


    @Impure
    public final void isStrictfp( boolean flag ) {
        setFlag(Constants.ACC_STRICT, flag);
    }


    @Pure
    public final boolean isStrictfp() {
        return (access_flags & Constants.ACC_STRICT) != 0;
    }


    @Impure
    public final void isSynthetic( boolean flag ) {
        setFlag(Constants.ACC_SYNTHETIC, flag);
    }


    @Pure
    public final boolean isSynthetic() {
        return (access_flags & Constants.ACC_SYNTHETIC) != 0;
    }


    @Impure
    public final void isAnnotation( boolean flag ) {
        setFlag(Constants.ACC_ANNOTATION, flag);
    }


    @Pure
    public final boolean isAnnotation() {
        return (access_flags & Constants.ACC_ANNOTATION) != 0;
    }


    @Impure
    public final void isEnum( boolean flag ) {
        setFlag(Constants.ACC_ENUM, flag);
    }


    @Pure
    public final boolean isEnum() {
        return (access_flags & Constants.ACC_ENUM) != 0;
    }
}
