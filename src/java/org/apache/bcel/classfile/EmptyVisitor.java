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
import org.checkerframework.dataflow.qual.SideEffectFree;
import org.checkerframework.dataflow.qual.Impure;

/**
 * Visitor with empty method bodies, can be extended and used in conjunction with the
 * DescendingVisitor class, e.g.
 *
 * By courtesy of David Spencer.
 *
 * @see DescendingVisitor
 * @version $Id$
 * 
 */
public class EmptyVisitor implements Visitor {

    @SideEffectFree
    protected EmptyVisitor() {
    }


    @Impure
    public void visitCode( Code obj ) {
    }


    @Impure
    public void visitCodeException( CodeException obj ) {
    }


    @Impure
    public void visitConstantClass( ConstantClass obj ) {
    }


    @Impure
    public void visitConstantDouble( ConstantDouble obj ) {
    }


    @Impure
    public void visitConstantFieldref( ConstantFieldref obj ) {
    }


    @Impure
    public void visitConstantFloat( ConstantFloat obj ) {
    }


    @Impure
    public void visitConstantInteger( ConstantInteger obj ) {
    }


    @Impure
    public void visitConstantInterfaceMethodref( ConstantInterfaceMethodref obj ) {
    }


    @Impure
    public void visitConstantLong( ConstantLong obj ) {
    }


    @Impure
    public void visitConstantMethodref( ConstantMethodref obj ) {
    }


    @Impure
    public void visitConstantNameAndType( ConstantNameAndType obj ) {
    }


    @Impure
    public void visitConstantPool( ConstantPool obj ) {
    }


    @Impure
    public void visitConstantString( ConstantString obj ) {
    }


    @Impure
    public void visitConstantUtf8( ConstantUtf8 obj ) {
    }


    @Impure
    public void visitConstantValue( ConstantValue obj ) {
    }


    @Impure
    public void visitDeprecated( Deprecated obj ) {
    }


    @Impure
    public void visitExceptionTable( ExceptionTable obj ) {
    }


    @Impure
    public void visitField( Field obj ) {
    }


    @Impure
    public void visitInnerClass( InnerClass obj ) {
    }


    @Impure
    public void visitInnerClasses( InnerClasses obj ) {
    }


    @Impure
    public void visitJavaClass( JavaClass obj ) {
    }


    @Impure
    public void visitLineNumber( LineNumber obj ) {
    }


    @Impure
    public void visitLineNumberTable( LineNumberTable obj ) {
    }


    @Impure
    public void visitLocalVariable( LocalVariable obj ) {
    }


    @Impure
    public void visitLocalVariableTable( LocalVariableTable obj ) {
    }


    @Impure
    public void visitMethod( Method obj ) {
    }


    @Impure
    public void visitSignature( Signature obj ) {
    }


    @Impure
    public void visitSourceFile( SourceFile obj ) {
    }


    @Impure
    public void visitSynthetic( Synthetic obj ) {
    }


    @Impure
    public void visitUnknown( Unknown obj ) {
    }


    @Impure
    public void visitStackMap( StackMap obj ) {
    }


    @SideEffectFree
    public void visitStackMapEntry( StackMapEntry obj ) {
    }
}
