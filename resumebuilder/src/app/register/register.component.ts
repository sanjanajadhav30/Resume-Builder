 import { Component } from '@angular/core';
import { Register } from '../models/register';
import { FormsModule } from '@angular/forms';
import { RegisterService } from '../services/register.service';
import { subscribeOn } from 'rxjs';
@Component({
 selector: 'app-register',
 standalone: true,
 imports: [FormsModule],
 templateUrl: './register.component.html',
 styleUrls: ['./register.component.css']   // ✅ fixed
 })
 export class RegisterComponent {
  reg:Register=new Register()

  constructor(private rs:RegisterService)
  {}

  submitdata()
  {
      
    
  }

 }
