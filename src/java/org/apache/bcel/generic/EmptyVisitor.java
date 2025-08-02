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
package org.apache.bcel.generic;
import org.checkerframework.dataflow.qual.Impure;
import org.checkerframework.dataflow.qual.SideEffectFree;

/**
 * Supplies empty method bodies to be overridden by subclasses.
 *
 * @version $Id$
 * @author  <A HREF="mailto:m.dahm@gmx.de">M. Dahm</A>
 */
public abstract class EmptyVisitor implements Visitor {

    @Impure
    public void visitStackInstruction( StackInstruction obj ) {
    }


    @Impure
    public void visitLocalVariableInstruction( LocalVariableInstruction obj ) {
    }


    @Impure
    public void visitBranchInstruction( BranchInstruction obj ) {
    }


    @Impure
    public void visitLoadClass( LoadClass obj ) {
    }


    @Impure
    public void visitFieldInstruction( FieldInstruction obj ) {
    }


    @SideEffectFree
    public void visitIfInstruction( IfInstruction obj ) {
    }


    @SideEffectFree
    public void visitConversionInstruction( ConversionInstruction obj ) {
    }


    @SideEffectFree
    public void visitPopInstruction( PopInstruction obj ) {
    }


    @SideEffectFree
    public void visitJsrInstruction( JsrInstruction obj ) {
    }


    @SideEffectFree
    public void visitGotoInstruction( GotoInstruction obj ) {
    }


    @SideEffectFree
    @Impure
    public void visitStoreInstruction( StoreInstruction obj ) {
    }


    @SideEffectFree
    public void visitTypedInstruction( TypedInstruction obj ) {
    }


    @SideEffectFree
    public void visitSelect( Select obj ) {
    }


    @SideEffectFree
    public void visitUnconditionalBranch( UnconditionalBranch obj ) {
    }


    @SideEffectFree
    public void visitPushInstruction( PushInstruction obj ) {
    }


    @SideEffectFree
    public void visitArithmeticInstruction( ArithmeticInstruction obj ) {
    }


    @SideEffectFree
    @Impure
    public void visitCPInstruction( CPInstruction obj ) {
    }


    @Impure
    public void visitInvokeInstruction( InvokeInstruction obj ) {
    }


    @Impure
    public void visitArrayInstruction( ArrayInstruction obj ) {
    }


    @Impure
    public void visitAllocationInstruction( AllocationInstruction obj ) {
    }


    @Impure
    public void visitReturnInstruction( ReturnInstruction obj ) {
    }


    @SideEffectFree
    public void visitFieldOrMethod( FieldOrMethod obj ) {
    }


    @Impure
    public void visitConstantPushInstruction( ConstantPushInstruction obj ) {
    }


    @SideEffectFree
    public void visitExceptionThrower( ExceptionThrower obj ) {
    }


    @SideEffectFree
    @Impure
    public void visitLoadInstruction( LoadInstruction obj ) {
    }


    @SideEffectFree
    public void visitVariableLengthInstruction( VariableLengthInstruction obj ) {
    }


    @Impure
    public void visitStackProducer( StackProducer obj ) {
    }


    @Impure
    public void visitStackConsumer( StackConsumer obj ) {
    }


    @Impure
    public void visitACONST_NULL( ACONST_NULL obj ) {
    }


    @Impure
    public void visitGETSTATIC( GETSTATIC obj ) {
    }


    @Impure
    public void visitIF_ICMPLT( IF_ICMPLT obj ) {
    }


    @Impure
    public void visitMONITOREXIT( MONITOREXIT obj ) {
    }


    @Impure
    public void visitIFLT( IFLT obj ) {
    }


    @Impure
    public void visitLSTORE( LSTORE obj ) {
    }


    @Impure
    public void visitPOP2( POP2 obj ) {
    }


    @Impure
    public void visitBASTORE( BASTORE obj ) {
    }


    @Impure
    public void visitISTORE( ISTORE obj ) {
    }


    @Impure
    public void visitCHECKCAST( CHECKCAST obj ) {
    }


    @Impure
    public void visitFCMPG( FCMPG obj ) {
    }


    @Impure
    public void visitI2F( I2F obj ) {
    }


    @Impure
    public void visitATHROW( ATHROW obj ) {
    }


    @Impure
    public void visitDCMPL( DCMPL obj ) {
    }


    @Impure
    public void visitARRAYLENGTH( ARRAYLENGTH obj ) {
    }


    @Impure
    public void visitDUP( DUP obj ) {
    }


    @Impure
    public void visitINVOKESTATIC( INVOKESTATIC obj ) {
    }


    @Impure
    public void visitLCONST( LCONST obj ) {
    }


    @Impure
    public void visitDREM( DREM obj ) {
    }


    @Impure
    public void visitIFGE( IFGE obj ) {
    }


    @Impure
    public void visitCALOAD( CALOAD obj ) {
    }


    @Impure
    public void visitLASTORE( LASTORE obj ) {
    }


    @Impure
    public void visitI2D( I2D obj ) {
    }


    @Impure
    public void visitDADD( DADD obj ) {
    }


    @Impure
    public void visitINVOKESPECIAL( INVOKESPECIAL obj ) {
    }


    @Impure
    public void visitIAND( IAND obj ) {
    }


    @Impure
    public void visitPUTFIELD( PUTFIELD obj ) {
    }


    @Impure
    public void visitILOAD( ILOAD obj ) {
    }


    @Impure
    public void visitDLOAD( DLOAD obj ) {
    }


    @Impure
    public void visitDCONST( DCONST obj ) {
    }


    @Impure
    public void visitNEW( NEW obj ) {
    }


    @Impure
    public void visitIFNULL( IFNULL obj ) {
    }


    @Impure
    public void visitLSUB( LSUB obj ) {
    }


    @Impure
    public void visitL2I( L2I obj ) {
    }


    @Impure
    public void visitISHR( ISHR obj ) {
    }


    @Impure
    public void visitTABLESWITCH( TABLESWITCH obj ) {
    }


    @Impure
    public void visitIINC( IINC obj ) {
    }


    @Impure
    public void visitDRETURN( DRETURN obj ) {
    }


    @Impure
    public void visitFSTORE( FSTORE obj ) {
    }


    @Impure
    public void visitDASTORE( DASTORE obj ) {
    }


    @Impure
    public void visitIALOAD( IALOAD obj ) {
    }


    @Impure
    public void visitDDIV( DDIV obj ) {
    }


    @Impure
    public void visitIF_ICMPGE( IF_ICMPGE obj ) {
    }


    @Impure
    public void visitLAND( LAND obj ) {
    }


    @Impure
    public void visitIDIV( IDIV obj ) {
    }


    @Impure
    public void visitLOR( LOR obj ) {
    }


    @Impure
    public void visitCASTORE( CASTORE obj ) {
    }


    @Impure
    public void visitFREM( FREM obj ) {
    }


    @Impure
    public void visitLDC( LDC obj ) {
    }


    @Impure
    public void visitBIPUSH( BIPUSH obj ) {
    }


    @Impure
    public void visitDSTORE( DSTORE obj ) {
    }


    @Impure
    public void visitF2L( F2L obj ) {
    }


    @Impure
    public void visitFMUL( FMUL obj ) {
    }


    @Impure
    public void visitLLOAD( LLOAD obj ) {
    }


    @Impure
    public void visitJSR( JSR obj ) {
    }


    @Impure
    public void visitFSUB( FSUB obj ) {
    }


    @Impure
    public void visitSASTORE( SASTORE obj ) {
    }


    @Impure
    public void visitALOAD( ALOAD obj ) {
    }


    @Impure
    public void visitDUP2_X2( DUP2_X2 obj ) {
    }


    @SideEffectFree
    @Impure
    public void visitRETURN( RETURN obj ) {
    }


    @Impure
    public void visitDALOAD( DALOAD obj ) {
    }


    @Impure
    public void visitSIPUSH( SIPUSH obj ) {
    }


    @Impure
    public void visitDSUB( DSUB obj ) {
    }


    @Impure
    public void visitL2F( L2F obj ) {
    }


    @Impure
    public void visitIF_ICMPGT( IF_ICMPGT obj ) {
    }


    @Impure
    public void visitF2D( F2D obj ) {
    }


    @Impure
    public void visitI2L( I2L obj ) {
    }


    @Impure
    public void visitIF_ACMPNE( IF_ACMPNE obj ) {
    }


    @Impure
    public void visitPOP( POP obj ) {
    }


    @Impure
    public void visitI2S( I2S obj ) {
    }


    @Impure
    public void visitIFEQ( IFEQ obj ) {
    }


    @Impure
    public void visitSWAP( SWAP obj ) {
    }


    @Impure
    public void visitIOR( IOR obj ) {
    }


    @Impure
    public void visitIREM( IREM obj ) {
    }


    @Impure
    public void visitIASTORE( IASTORE obj ) {
    }


    @Impure
    public void visitNEWARRAY( NEWARRAY obj ) {
    }


    @Impure
    public void visitINVOKEINTERFACE( INVOKEINTERFACE obj ) {
    }


    @Impure
    public void visitINEG( INEG obj ) {
    }


    @Impure
    public void visitLCMP( LCMP obj ) {
    }


    @Impure
    public void visitJSR_W( JSR_W obj ) {
    }


    @Impure
    public void visitMULTIANEWARRAY( MULTIANEWARRAY obj ) {
    }


    @Impure
    public void visitDUP_X2( DUP_X2 obj ) {
    }


    @Impure
    public void visitSALOAD( SALOAD obj ) {
    }


    @Impure
    public void visitIFNONNULL( IFNONNULL obj ) {
    }


    @Impure
    public void visitDMUL( DMUL obj ) {
    }


    @Impure
    public void visitIFNE( IFNE obj ) {
    }


    @Impure
    public void visitIF_ICMPLE( IF_ICMPLE obj ) {
    }


    @Impure
    public void visitLDC2_W( LDC2_W obj ) {
    }


    @Impure
    public void visitGETFIELD( GETFIELD obj ) {
    }


    @Impure
    public void visitLADD( LADD obj ) {
    }


    @SideEffectFree
    public void visitNOP( NOP obj ) {
    }


    @Impure
    public void visitFALOAD( FALOAD obj ) {
    }


    @Impure
    public void visitINSTANCEOF( INSTANCEOF obj ) {
    }


    @Impure
    public void visitIFLE( IFLE obj ) {
    }


    @Impure
    public void visitLXOR( LXOR obj ) {
    }


    @Impure
    public void visitLRETURN( LRETURN obj ) {
    }


    @Impure
    public void visitFCONST( FCONST obj ) {
    }


    @Impure
    public void visitIUSHR( IUSHR obj ) {
    }


    @Impure
    public void visitBALOAD( BALOAD obj ) {
    }


    @Impure
    public void visitDUP2( DUP2 obj ) {
    }


    @Impure
    public void visitIF_ACMPEQ( IF_ACMPEQ obj ) {
    }


    @SideEffectFree
    @Impure
    public void visitIMPDEP1( IMPDEP1 obj ) {
    }


    @Impure
    public void visitMONITORENTER( MONITORENTER obj ) {
    }


    @Impure
    public void visitLSHL( LSHL obj ) {
    }


    @Impure
    public void visitDCMPG( DCMPG obj ) {
    }


    @Impure
    public void visitD2L( D2L obj ) {
    }


    @SideEffectFree
    @Impure
    public void visitIMPDEP2( IMPDEP2 obj ) {
    }


    @Impure
    public void visitL2D( L2D obj ) {
    }


    @Impure
    public void visitRET( RET obj ) {
    }


    @Impure
    public void visitIFGT( IFGT obj ) {
    }


    @Impure
    public void visitIXOR( IXOR obj ) {
    }


    @Impure
    public void visitINVOKEVIRTUAL( INVOKEVIRTUAL obj ) {
    }


    @Impure
    public void visitFASTORE( FASTORE obj ) {
    }


    @Impure
    public void visitIRETURN( IRETURN obj ) {
    }


    @Impure
    public void visitIF_ICMPNE( IF_ICMPNE obj ) {
    }


    @Impure
    public void visitFLOAD( FLOAD obj ) {
    }


    @Impure
    public void visitLDIV( LDIV obj ) {
    }


    @Impure
    public void visitPUTSTATIC( PUTSTATIC obj ) {
    }


    @Impure
    public void visitAALOAD( AALOAD obj ) {
    }


    @Impure
    public void visitD2I( D2I obj ) {
    }


    @Impure
    public void visitIF_ICMPEQ( IF_ICMPEQ obj ) {
    }


    @Impure
    public void visitAASTORE( AASTORE obj ) {
    }


    @Impure
    public void visitARETURN( ARETURN obj ) {
    }


    @Impure
    public void visitDUP2_X1( DUP2_X1 obj ) {
    }


    @Impure
    public void visitFNEG( FNEG obj ) {
    }


    @SideEffectFree
    public void visitGOTO_W( GOTO_W obj ) {
    }


    @Impure
    public void visitD2F( D2F obj ) {
    }


    @SideEffectFree
    public void visitGOTO( GOTO obj ) {
    }


    @Impure
    public void visitISUB( ISUB obj ) {
    }


    @Impure
    public void visitF2I( F2I obj ) {
    }


    @Impure
    public void visitDNEG( DNEG obj ) {
    }


    @Impure
    public void visitICONST( ICONST obj ) {
    }


    @Impure
    public void visitFDIV( FDIV obj ) {
    }


    @Impure
    public void visitI2B( I2B obj ) {
    }


    @Impure
    public void visitLNEG( LNEG obj ) {
    }


    @Impure
    public void visitLREM( LREM obj ) {
    }


    @Impure
    public void visitIMUL( IMUL obj ) {
    }


    @Impure
    public void visitIADD( IADD obj ) {
    }


    @Impure
    public void visitLSHR( LSHR obj ) {
    }


    @Impure
    public void visitLOOKUPSWITCH( LOOKUPSWITCH obj ) {
    }


    @Impure
    public void visitDUP_X1( DUP_X1 obj ) {
    }


    @Impure
    public void visitFCMPL( FCMPL obj ) {
    }


    @Impure
    public void visitI2C( I2C obj ) {
    }


    @Impure
    public void visitLMUL( LMUL obj ) {
    }


    @Impure
    public void visitLUSHR( LUSHR obj ) {
    }


    @Impure
    public void visitISHL( ISHL obj ) {
    }


    @Impure
    public void visitLALOAD( LALOAD obj ) {
    }


    @Impure
    public void visitASTORE( ASTORE obj ) {
    }


    @Impure
    public void visitANEWARRAY( ANEWARRAY obj ) {
    }


    @Impure
    public void visitFRETURN( FRETURN obj ) {
    }


    @Impure
    public void visitFADD( FADD obj ) {
    }


    @SideEffectFree
    @Impure
    public void visitBREAKPOINT( BREAKPOINT obj ) {
    }
}
